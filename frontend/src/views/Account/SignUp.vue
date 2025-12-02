<template>
    <div class = "background">
        <div class="input-box">
            <h2 class="title">회원가입</h2>
            <div class = "email">
                <input v-model="email" type="email" placeholder="이메일을 입력하세요" required>
                <label>이메일 (ID) :</label>
            </div>
            <div class = "password">
                <input v-model="password" type="password" placeholder="비밀번호를 입력하세요" required>
                <label>비밀번호 :</label>
            </div>
            <div v-if="errorMessage" class="error-message">
                {{ errorMessage }}
            </div>
            <div class="register">
                <button @click="register">회원가입</button>
            </div>
            <div class="login-link">
                <p>이미 계정이 있으신가요? <router-link to="/accounts/signin">로그인</router-link></p>
            </div>
        </div>
    </div>
</template>
<script setup>
import { ref } from "vue";
import {axiosInstance} from '@/axios';
import { useStore } from 'vuex';
import { useRouter } from "vue-router";

const store = useStore();
const router = useRouter();

const email = ref('');
const password = ref('');
const errorMessage = ref('');

const userStore = 'userStore';

const register = () => {
    errorMessage.value = '';
    
    // 이메일 검증
    if (!email.value) {
        errorMessage.value = '이메일을 입력해주세요.';
        return;
    }
    
    // 이메일 형식 검증
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email.value)) {
        errorMessage.value = '올바른 이메일 형식을 입력해주세요.';
        return;
    }
    
    // 비밀번호 검증
    if (!password.value) {
        errorMessage.value = '비밀번호를 입력해주세요.';
        return;
    }
    
    // 비밀번호 길이 검증
    if (password.value.length < 6) {
        errorMessage.value = '비밀번호는 최소 6자 이상이어야 합니다.';
        return;
    }
    
    // 회원가입 요청 (ID와 password만 전송)
    axiosInstance.post('/user-service/accounts/signup', 
        {   user_email: email.value,
            password: password.value,
            user_name: email.value.split('@')[0], // 이메일 앞부분을 이름으로 사용
            role: 'USER', // 기본 역할
            student_number: 0,
            university: null,
            department: null,
            picture_url: null
        })
        .then((res) => {
            if(res.data) {
                store.commit(`${userStore}/setUserId`, res.data.user_id);
                store.commit(`${userStore}/setJwtToken`, res.data.jwtToken);
                store.commit(`${userStore}/setRole`, res.data.role);

                // 회원가입 성공 시 로그인 페이지로 이동
                router.push('/accounts/signin');
            }
        })
        .catch((error) => {
            if (error.response && error.response.status === 409) {
                errorMessage.value = '이미 가입된 이메일입니다.';
            } else {
                errorMessage.value = '회원가입 중 오류가 발생했습니다. 다시 시도해주세요.';
                console.error(error)
            }
            console.error('Register error:', error);
        })
}
</script>
<style scoped>
.background{
    width: 100%;
    height: 100vh;
    position: fixed;
    overflow: hidden;
    background-size: cover;
    background-repeat: no-repeat;
    background-position: center;
    top: 0;
    bottom: 0;
    left: 0;
    right: 0;
    margin: 0px;
    background-color: #F5F6FA;
    background-image: url('../../assets/RegisterPage.png')
}
.input-box{
    width: 60vh;
    float: right;
    margin-right: 100px;
    margin-top: 7em;
    height: 70vh;
    background-color: #F5F6FA;
    border-radius: 15px;
}
.title {
  text-align: center;
  font-size: 28px;
  font-weight: 600;
  color: #3772FF;
  margin-top: 40px;
  margin-bottom: 30px;
}

.email,
.password,
.register {
  position: relative;
  width: 300px;
  margin-left: 50px;
  margin-top: 35px;
}

.login-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
}

.login-link a {
  color: #3772FF;
  text-decoration: none;
  font-weight: 600;
}

.login-link a:hover {
  text-decoration: underline;
}

.error-message {
  color: #e74c3c;
  font-size: 14px;
  margin-left: 50px;
  margin-top: 15px;
  padding: 10px;
  background-color: #fee;
  border-radius: 4px;
  width: 300px;
}
input {
  background-color: #DBE6FF;
  border: none;
  font-size: 15px;
  width: 280px;
  height: 42px;
  border-radius : 10px;
  position: relative;
  z-index: 5;
  padding-left: 20px;
}

label {
  position: absolute;
  left: 3px;
  font-size: 16px;
  bottom: 47px;
  font-weight: 600;
  transition: all .2s;
}
button{
    font-size: 15px;
    position: relative;
    border: 1px solid #3772FF;
    width: 303px;
    height: 45px;
    border-radius : 10px;
    background-color: #3772FF;
    color: white;
    font-weight: 600;
    cursor: pointer;
}
</style>