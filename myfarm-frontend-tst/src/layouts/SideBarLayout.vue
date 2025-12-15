<template>
  <div class="sidebar-layout">

    <!-- SIDEBAR -->
    <aside class="sidebar">
      <img class="logo" src="../assets/myfarmlogo.svg" >

      <nav>
        <ul>

          <li>
            <router-link
                :to="dashboardRoute"
                class="menu-item"
                exact-active-class="router-link-active"
                exact
            >
              <img src="../assets/dash_icon.svg" class="icon"/>
              <span>Dashboard</span>
            </router-link>
          </li>



          <li>
            <router-link to="/parcels" class="menu-item">
              <img src="../assets/parcel_icon.svg" class="icon"/>
              <span>Parcels</span>
            </router-link>
          </li>



          <li>
            <router-link to="/vehicles" class="menu-item">
              <img src="../assets/vehicle_icon.svg" class="icon"/>
              <span>Vehicles</span>
            </router-link>
          </li>

          <li>
            <router-link to="/works" class="menu-item">
              <img src="../assets/work_icon.svg" class="icon"/>
              <span>Works</span>
            </router-link>
          </li>

          <!-- <li>
            <router-link to="/employees" class="menu-item">
              <img src="../assets/workers_icon.svg" class="icon"/>
              <span>Employees</span>
            </router-link>
          </li> -->

          <!--<li>
            <router-link to="/animals" class="menu-item">
              <img src="../assets/animal_icon.svg" class="icon"/>
              <span>Animals</span>
            </router-link>
          </li> -->

          <li v-if="role === 'ROLE_ADMIN'">
            <router-link to="/statistics" class="menu-item">
              <img src="../assets/statistic_icon.svg" class="icon"/>
              <span>Statistic</span>
            </router-link>
          </li>

        </ul>
      </nav>

      <div class="logout">
        <button class="logoutButton" @click="logout">Logout</button>
        <div class="logged-as">
          <span>Logged in as</span>
          <p>{{ username }}</p>
        </div>

      </div>


    </aside>

    <!-- MAIN CONTENT -->
    <main class="content">

      <section class="page">
        <router-view />
      </section>

    </main>

  </div>
</template>


<script setup>
import {computed, ref} from "vue";
import axios from "../api";
import { useRouter } from "vue-router";
const role = localStorage.getItem("role");

const dashboardRoute = computed(() => {
  return role === "ROLE_USER" ? "/user-dashboard" : "/";
});
const router = useRouter();
const username = ref(localStorage.getItem("username") || "Unknown");



function logout()
{
  localStorage.removeItem("authHeader");
  localStorage.removeItem("role");
  localStorage.removeItem("username");
  router.push("/login");
}


</script>



<style scoped>

.sidebar-layout
{

  display: flex;
  padding: 20px;

}

/* Sidebar */
.sidebar
{
  width: 240px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;

  backdrop-filter: blur(20px);
  background: rgba(13, 42, 67, 0.25);
  border-radius: 20px;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
}

/* LOGO */
.logo
{
  width: 70%;
  margin-bottom: 30px;
  align-self: center;
}

/* NAVIGATION LIST */
.sidebar ul
{
  padding: 0;
  list-style: none;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

/* MENU ITEMS */
.menu-item
{
  display: flex;
  align-items: center;
  gap: 10px;          /* ikon és text közötti gap */

  padding: 10px 14px;
  border-radius: 12px;

  text-decoration: none;
  font-size: 16px;
  font-weight: 500;

  color: white;
  opacity: 0.8;

  transition: 0.2s ease;
}

/* Ikon méret */
.icon
{
  width: 24px;
  height: 24px;
}

/* HOVER */
.menu-item:not(.router-link-active):hover
{
  opacity: 1;
  background: rgba(255,255,255,0.15);
}



/* ACTIVE ITEM – button highlight */
.router-link-active
{
  background: linear-gradient(90deg, #4C92E9, #98C6FF);
  opacity: 1 !important;
  color: white !important;
  border-radius: 12px;
  font-weight: 600;
}



/* LOGOUT SECTION */
.logout
{
  display: flex;
  flex-direction: column;
  align-items: center;
 margin-top: 130px;
  gap: 10px;
}

/* Logout button */
.logoutButton
{
  border: 2px solid red;
  color: red;
  background: transparent;
  border-radius: 20px;
  padding: 8px 50px;
  font-size: 16px;
  cursor: pointer;
  transition: 0.2s;
}

.logoutButton:hover
{
  background: rgba(255,0,0,0.15);
}

/* Logged in text */
.logged-as
{
  text-align: center;
  color: #BBC2BE;
  font-size: 14px;
  line-height: 16px;
}

.logged-as p
{
  margin-top: 4px;
  color: white;
  font-weight: bold;
  font-size: 16px;
}

/* Main content */
.content
{
  flex: 1;
  padding-left: 30px;
}

.page
{
  flex: 1;
}
</style>

