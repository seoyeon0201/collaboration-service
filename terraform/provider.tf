provider "ncloud" {
  region      = "KR"
  site        = "pub"
  support_vpc = "true"
}

terraform {
  required_providers {
    ncloud = {
      source = "NaverCloudPlatform/ncloud"
      version = ">= 2.3.19"
    }
  }
}