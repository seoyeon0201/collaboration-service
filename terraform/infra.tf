# VPC 생성
resource "ncloud_vpc" "vpc" {
  name            = "vpc"
  ipv4_cidr_block = "10.0.0.0/16"
}

# Public Subnet (GEN)
resource "ncloud_subnet" "public_subnet" {
  vpc_no         = ncloud_vpc.vpc.id
  subnet         = "10.0.1.0/24"
  zone           = "KR-1"
  network_acl_no = ncloud_vpc.vpc.default_network_acl_no
  subnet_type    = "PUBLIC"
  name           = "public-subnet"
  usage_type     = "GEN"
}

# Private Subnet (GEN)
resource "ncloud_subnet" "private_subnet" {
  vpc_no         = ncloud_vpc.vpc.id
  subnet         = "10.0.2.0/24"
  zone           = "KR-1"
  network_acl_no = ncloud_vpc.vpc.default_network_acl_no
  subnet_type    = "PRIVATE"
  name           = "private-subnet"
  usage_type     = "GEN"
}

# Public Subnet (LoadBalancer)
resource "ncloud_subnet" "lb_public_subnet" {
  vpc_no         = ncloud_vpc.vpc.id
  subnet         = "10.0.3.0/24"
  zone           = "KR-1"
  network_acl_no = ncloud_vpc.vpc.default_network_acl_no
  subnet_type    = "PUBLIC"
  name           = "lb-public-subnet"
  usage_type     = "LOADB"
}

# Private Subnet (LoadBalancer)
resource "ncloud_subnet" "lb_private_subnet" {
  vpc_no         = ncloud_vpc.vpc.id
  subnet         = "10.0.4.0/24"
  zone           = "KR-1"
  network_acl_no = ncloud_vpc.vpc.default_network_acl_no
  subnet_type    = "PRIVATE"
  name           = "lb-private-subnet"
  usage_type     = "LOADB"
}

# NAT Subnet (NAT)
resource "ncloud_subnet" "nat_subnet" {
  vpc_no         = ncloud_vpc.vpc.id
  subnet         = "10.0.5.0/24"
  zone           = "KR-1"
  network_acl_no = ncloud_vpc.vpc.default_network_acl_no
  subnet_type    = "PUBLIC"
  name           = "nat-subnet"
  usage_type     = "NATGW"
}

# NAT Gateway
resource "ncloud_nat_gateway" "nat_gw" {
  vpc_no    = ncloud_vpc.vpc.vpc_no
  subnet_no = ncloud_subnet.nat_subnet.subnet_no
  zone      = "KR-1"
  name      = "nat-gw"
}

# Private Subnet용 Route Table
resource "ncloud_route_table" "private_rt" {
  vpc_no                = ncloud_vpc.vpc.vpc_no
  supported_subnet_type = "PRIVATE"
  name                  = "private-route-table"
}

# Private → NAT Gateway로 기본 라우트 추가
resource "ncloud_route" "private_nat_route" {
  route_table_no         = ncloud_route_table.private_rt.id
  destination_cidr_block = "0.0.0.0/0"
  target_type            = "NATGW"
  target_name            = ncloud_nat_gateway.nat_gw.name
  target_no              = ncloud_nat_gateway.nat_gw.id
}

# Private Subnet과 Route Table 연결
resource "ncloud_route_table_association" "private_assoc" {
  route_table_no = ncloud_route_table.private_rt.id
  subnet_no      = ncloud_subnet.private_subnet.subnet_no
}

# NKS 버전 조회
data "ncloud_nks_versions" "version" {
  hypervisor_code = "KVM"
  filter {
    name = "value"
    values = ["1.27"]
    regex = true
  }
}

# SSH 로그인 키 생성
resource "ncloud_login_key" "loginkey" {
  key_name = "sy-login-key"
}

# NKS 클러스터 생성
resource "ncloud_nks_cluster" "cluster" {
  cluster_type         = "SVR.VNKS.STAND.C002.M008.G003"
  k8s_version          = "1.33.4-nks.2"
  login_key_name       = ncloud_login_key.loginkey.key_name
  name                 = "nks-cluster"
  hypervisor_code      = "KVM"
  lb_private_subnet_no = ncloud_subnet.lb_private_subnet.subnet_no
  lb_public_subnet_no  = ncloud_subnet.lb_public_subnet.subnet_no
  kube_network_plugin  = "cilium"
  subnet_no_list       = [ncloud_subnet.private_subnet.subnet_no]
  vpc_no               = ncloud_vpc.vpc.vpc_no
  public_network       = false
  zone                 = "KR-1"
  return_protection    = false
}

data "ncloud_nks_server_images" "image"{
  hypervisor_code = "KVM"
  filter {
    name = "label"
    values = ["ubuntu-22.04"]
    regex = true
  }
}

data "ncloud_nks_server_products" "product"{
  software_code = data.ncloud_nks_server_images.image.images[0].value
  zone = "KR-1"

  filter {
    name = "product_type"
    values = [ "STAND"]
  }

  filter {
    name = "cpu_count"
    values = [ "2"]
  }

  filter {
    name = "memory_size"
    values = [ "8GB" ]
  }
}

# NKS Node Pool
resource "ncloud_nks_node_pool" "node_pool" {
  cluster_uuid   = ncloud_nks_cluster.cluster.uuid
  node_pool_name = "sample-node-pool"
  node_count     = 2
  software_code    = data.ncloud_nks_server_images.image.images[0].value
  server_spec_code = data.ncloud_nks_server_products.product.products.0.value
  subnet_no_list = [ncloud_subnet.private_subnet.subnet_no]
  storage_size = 200
  autoscale {
    enabled = false
    min = 2
    max = 2
  }
}