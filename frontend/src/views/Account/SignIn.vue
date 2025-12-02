<template>
    <div class = "background">
        <div class = "logo-box">
            <h1 class = "logo">Co<span>Work</span></h1>
            <p>CoWork는 학생들이 팀프로젝트를 하는 과정을 투명하게 공개하여</p>
            <p>교수님이 보다 객관적인 평가를 할 수 있게 도와줍니다.</p>
        </div>
        <div class = "login-form">
            <form @submit.prevent="login" class="login-form-container">
                <div class="form-group">
                    <label for="email">이메일</label>
                    <input 
                        id="email" 
                        type="email" 
                        v-model="email" 
                        placeholder="이메일을 입력하세요"
                        required
                        class="form-input"
                    />
                </div>
                <div class="form-group">
                    <label for="password">비밀번호</label>
                    <input 
                        id="password" 
                        type="password" 
                        v-model="password" 
                        placeholder="비밀번호를 입력하세요"
                        required
                        class="form-input"
                    />
                </div>
                <div v-if="errorMessage" class="error-message">
                    {{ errorMessage }}
                </div>
                <button type="submit" class="login-button">로그인</button>
            </form>
            <div class="signup-link">
                <p>계정이 없으신가요? <router-link to="/accounts/signup">회원가입</router-link></p>
            </div>
        </div>
        
    </div>
</template>
<script setup>
import { ref } from 'vue';
import { axiosInstance } from '../../axios';
import { useRoute, useRouter } from 'vue-router';
import { useStore } from 'vuex';

const store = useStore();
const route = useRoute();
const router = useRouter();

const email = ref('');
const password = ref('');
const errorMessage = ref('');

const redirectURL = route.query.redirectURI;  //로그인 후 redirect할 uri
if (redirectURL){
    const uriArr = redirectURL.split("/");
    console.log(uriArr);
    if(redirectURL != "/alarmList/view" && uriArr[1] != 'dashboard' && uriArr[1] != 'user-info'){
        store.commit('setRedirectURL', redirectURL );
    } else if(uriArr[2] == "teamsByPro"){
        store.commit('setRedirectURL', `/dashboard/professor/teams/${uriArr[3]}`)
    }
    else {
        store.commit('setRedirectURL', null);
    }   
}

const registerStore = 'registerStore';
const userStore = 'userStore';

const login = async () => {
    errorMessage.value = '';
    
    try {
        const response = await axiosInstance.post('/user-service/accounts/login', {
            email: email.value,
            password: password.value
        });
        
        if (response.data) {
            store.commit(`${userStore}/setUserId`, response.data.user_id);
            store.commit(`${userStore}/setJwtToken`, response.data.jwtToken);
            store.commit(`${userStore}/setRole`, response.data.role);
            
            const redirectURLValue = store.state.redirectURL;
            if (redirectURLValue != null) {
                store.commit('setRedirectURL', null);
                router.push(`${redirectURLValue}`);
            } else {
                router.push(`/dashboard/${response.data.role}/${response.data.user_id}`);
            }
        }
    } catch (error) {
        if (error.response && error.response.status === 401) {
            errorMessage.value = '이메일 또는 비밀번호가 올바르지 않습니다.';
        } else {
            errorMessage.value = '로그인 중 오류가 발생했습니다. 다시 시도해주세요.';
        }
        console.error('Login error:', error);
    }
}
</script>
<style scoped>
@import url('https://fonts.googleapis.com/css2?family=REM:ital,wght@1,800&display=swap');
.logo{
  margin-top: 150px;
  font-family: 'REM', sans-serif;
  font-size: 80px;

}
.logo span{
  color: #3772FF;
}

.logo-box{
    text-align: left;
    margin-left: 150px;
}
p{
    margin-left: 5px;
}
.login-form{
    margin-top: 50px;
    text-align: left;
    margin-left: 155px;
}

.login-form-container {
    max-width: 400px;
}

.form-group {
    margin-bottom: 20px;
}

.form-group label {
    display: block;
    margin-bottom: 8px;
    font-weight: 500;
    color: #333;
}

.form-input {
    width: 100%;
    padding: 12px;
    border: 1px solid #ddd;
    border-radius: 4px;
    font-size: 14px;
    box-sizing: border-box;
}

.form-input:focus {
    outline: none;
    border-color: #3772FF;
    box-shadow: 0 0 0 3px rgba(55, 114, 255, 0.1);
}

.login-button {
    width: 100%;
    padding: 12px;
    background-color: #3772FF;
    color: white;
    border: none;
    border-radius: 4px;
    font-size: 16px;
    font-weight: 500;
    cursor: pointer;
    transition: background-color 0.3s;
}

.login-button:hover {
    background-color: #2a5fd9;
}

.login-button:active {
    background-color: #1e4ba8;
}

.signup-link {
    text-align: center;
    margin-top: 20px;
    font-size: 14px;
}

.signup-link a {
    color: #3772FF;
    text-decoration: none;
    font-weight: 600;
}

.signup-link a:hover {
    text-decoration: underline;
}

.error-message {
    color: #e74c3c;
    font-size: 14px;
    margin-bottom: 15px;
    padding: 10px;
    background-color: #fee;
    border-radius: 4px;
}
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
    background-image: url('../../assets/LoginPage.png')
}
</style>