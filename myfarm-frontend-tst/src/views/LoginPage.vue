<template>
  <div class="login-bg">

    <div class="login-box">

      <img src="../assets/myfarm_logo_black.svg" class="logo"/>

      <input
          v-model="username"
          type="text"
          placeholder="username"
          class="input"
      />

      <input
          v-model="password"
          type="password"
          placeholder="password"
          class="input"
      />

      <button class="login-btn" @click="login">Log In</button>

      <p v-if="error" class="error">Invalid username or password</p>

    </div>

  </div>
</template>

<script setup>
import { ref } from "vue";
import axios from "../api.js";
import { useRouter } from "vue-router";

const username = ref("");
const password = ref("");
const error = ref(false);
const router = useRouter();



async function login() {
  try {
    error.value = false;

    const authHeader = "Basic " + btoa(username.value + ":" + password.value);

    const res = await axios.get("/auth/me", {
      headers: {
        Authorization: authHeader
      }
    });

    localStorage.setItem("authHeader", authHeader);
    localStorage.setItem("role", res.data.role);
    localStorage.setItem("username", res.data.username);

    router.push("/");
  } catch (e) {
    error.value = true;
  }
}



</script>

<style scoped>
.login-bg
{

  width: 100vw;
  height: 100vh;

  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
  width: 420px;
  padding: 40px;
  background: rgba(255,255,255,0.15);
  backdrop-filter: blur(15px);
  border-radius: 30px;
  box-shadow: 0 0 40px rgba(0,0,0,0.3);

  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
}

.logo {
  width: 60%;
  margin-bottom: 10px;
}

.input {
  width: 100%;
  padding: 14px 18px;
  background: rgba(255,255,255,0.25);
  border: none;
  border-radius: 20px;
  color: white;
  font-size: 18px;
  outline: none;
}

.input::placeholder {
  color: rgba(255,255,255,0.8);
}

.login-btn {
  width: 100%;
  padding: 14px;
  margin-top: 10px;

  background: linear-gradient(90deg, #1B8FCC, #35CFCF);
  color: white;
  border: none;
  border-radius: 25px;
  font-size: 20px;
  font-weight: 600;
  cursor: pointer;
}

.error {
  color: #ff7070;
  margin-top: 5px;
}
</style>
