<template>
  <div class="parcels-wrapper">

    <!-- MAIN GLASS PANEL -->
    <div class="glass-panel">

      <!-- TOP BAR -->
      <div class="top-bar">

        <!-- SEARCH -->
        <div class="search-box">
          <input type="text" v-model="search" placeholder="Search for vehicles"/>
          <img src="../assets/search_logo.svg" class="search-icon"/>
        </div>

        <!-- FILTER -->
        <div class="filter-box" @click="toggleDropdown">
          <span>{{ selectedFilter }}</span>
          <img src="../assets/down_arrow_logo.svg" class="arrow"/>
        </div>

        <!-- FILTER OPTIONS -->
        <div v-if="dropdownOpen" class="dropdown-list">
          <div class="dropdown-item" @click="selectFilter('All')">All</div>
          <div class="dropdown-item" @click="selectFilter('Tractor')">Tractor</div>
          <div class="dropdown-item" @click="selectFilter('Harvester')">Harvester</div>
          <div class="dropdown-item" @click="selectFilter('Trailer')">Trailer</div>
          <div class="dropdown-item" @click="selectFilter('Seeder')">Seeder</div>
        </div>

      </div>

      <!-- VEHICLE GRID -->
      <div class="parcel-grid">

        <div
            v-for="v in filteredVehicles"
            :key="v.id"
            class="parcel-card"
            :class="{ 'needs-repair': v.needRepair }"
            @click="role === 'ROLE_USER' ? openUserPopupFn(v) : openEdit(v)"
        >

          <div class="icon-circle" :class="{ 'repair-icon': v.needRepair }">
            <img src="../assets/tractor_logo.svg"/>
          </div>

          <p class="type">{{ v.vehicleType }}</p>
          <p class="name">{{ v.brand }}</p>
          <p class="model">{{ v.model }}</p>
          <p class="hectare">{{ v.year }}</p>

          <!-- Repair badge -->
          <div v-if="v.needRepair">
            <!--   <img src="../assets/warning_logo.svg" class="warning"/> -->
              <p class="repair-badge">Needs Repair</p>
            </div>


            <p v-if="role === 'ROLE_ADMIN'" class="vehicleId">
              Vehicle #{{ v.id }}
            </p>

          </div>


        </div>

      </div>

      <!-- ADD BUTTON -->
    <button v-if="role === 'ROLE_ADMIN'" class="add-btn" @click="showPopup = true">
      + New Vehicle
    </button>

    <!-- Admin create/edit popups -->
    <NewVehiclePopup
        v-if="showPopup"
        @close="showPopup = false"
        @saved="loadVehicles"
    />

    <EditVehiclePopup
        v-if="showEdit"
        :vehicle="selectedVehicle"
        @close="showEdit = false"
        @saved="refresh"
        @deleted="refresh"
    />

    <!-- USER ACTION POPUP -->
    <UserActionPopup
        v-if="openUserPopup"
        :title="'Vehicle: ' + selectedVehicle.brand"
        message="Report this vehicle as damaged?"
        buttonText="Report"
        :onConfirm="reportVehicle"
        @close="openUserPopup = false"
        @confirmed="refresh"
    />

  </div>
</template>



<script setup>
import { ref, computed, onMounted } from "vue";
import axios from "../api";
import NewVehiclePopup from "../components/NewVehiclePopup.vue";
import EditVehiclePopup from "../components/EditVehiclePopup.vue";
import UserActionPopup from "../components/UserActionPopup.vue";

/* DATA */
const vehicles = ref([]);
const search = ref("");
const selectedFilter = ref("All");
const dropdownOpen = ref(false);

const role = ref(localStorage.getItem("role"));  // <-- FIXED

/* ADMIN POPUPS */
const showPopup = ref(false);
const selectedVehicle = ref(null);
const showEdit = ref(false);

/* USER POPUP */
const openUserPopup = ref(false);

/* LOAD ALL VEHICLES */
async function loadVehicles()
{
  try
  {
    const res = await axios.get("/vehicles");
    vehicles.value = res.data;
  }
  catch (e)
  {
    console.error("Failed to load vehicles", e);
  }
}

onMounted(() => loadVehicles());

/* FILTER + SEARCH */
function toggleDropdown()
{
  dropdownOpen.value = !dropdownOpen.value;
}

function selectFilter(option)
{
  selectedFilter.value = option;
  dropdownOpen.value = false;
}

const filteredVehicles = computed(() => {
  return vehicles.value.filter(v => {

    // USER: hide needfix vehicles
    if (role.value === "ROLE_USER" && v.needRepair)
    {
      return false;
    }

    const matchesSearch =
        (v.brand + " " + v.model)
            .toLowerCase()
            .includes(search.value.toLowerCase());

    const matchesFilter =
        selectedFilter.value === "All" ||
        v.vehicleType === selectedFilter.value;

    return matchesSearch && matchesFilter;
  });
});



/* ADMIN FUNCTIONS */
function openEdit(vehicle)
{
  selectedVehicle.value = vehicle;
  showEdit.value = true;
}

function refresh()
{
  showEdit.value = false;
  loadVehicles();
}


/* USER FUNCTIONS */
function openUserPopupFn(vehicle)
{
  selectedVehicle.value = vehicle;
  openUserPopup.value = true;
}

async function reportVehicle()
{
  try {
    await axios.put(`/vehicles/${selectedVehicle.value.id}/report`);
    openUserPopup.value = false;
    loadVehicles();
  } catch (e)
  {
    console.error("Report failed", e);
  }
}

</script>



<style scoped>

.parcels-wrapper
{
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.top-bar
{
  width: 90%;
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
  position: relative;
}

.search-box
{
  width: 280px;
  height: 42px;
  position: relative;
  display: flex;
  align-items: center;
  background: rgba(255,255,255,0.20);
  backdrop-filter: blur(10px);
  border-radius: 12px;
}

.search-box input
{
  width: 100%;
  padding-left: 15px;
  padding-right: 40px;
  background: transparent;
  border: none;
  outline: none;
  font-size: 16px;
  color: white;
}

.search-icon {
  position: absolute;
  right: 12px;
  width: 18px;
  opacity: 0.8;
}

.filter-box {
  height: 42px;
  padding: 0 14px;
  display: flex;
  align-items: center;
  gap: 10px;
  background: rgba(255,255,255,0.20);
  backdrop-filter: blur(10px);
  border-radius: 12px;
  font-size: 16px;
  color: white;
  cursor: pointer;
}

.dropdown-list {
  position: absolute;
  top: 50px;
  right: 0;
  backdrop-filter: blur(12px);
  background: rgba(255,255,255,0.20);
  border-radius: 12px;
  padding: 8px 0;
  width: 160px;
  z-index: 20;
}

.dropdown-item {
  padding: 10px 14px;
  color: white;
  cursor: pointer;
}
.dropdown-item:hover { background: rgba(255,255,255,0.25); }

.glass-panel {
  width: 90%;
  height: calc(100vh - 220px);
  border-radius: 20px;
  backdrop-filter: blur(12px);
  background: rgba(10, 26, 20, 0.18);
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
  padding: 25px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.parcel-grid {
  width: 100%;
  height: 100%;
  overflow-y: auto;
  padding-right: 10px;
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  gap: 20px;
}

.parcel-card {
  backdrop-filter: blur(15px);
  background: rgba(255,255,255,0.15);
  border-radius: 18px;
  padding: 20px;
  text-align: center;
  color: white;
  transition: 0.2s ease;
}
.parcel-card:hover { background: rgba(255,255,255,0.25); }

.icon-circle {
  width: 70px;
  height: 70px;
  background: white;
  border-radius: 50%;
  margin: 0 auto;
  display: flex;
  justify-content: center;
  align-items: center;
}
.icon-circle img { width: 42px; }

.type { margin-top: 12px; font-size: 18px; }
.name { font-size: 20px; font-weight: bold; }
.hectare { opacity: 0.9; }
.vehicleId { color: tomato; font-style: italic }


.needs-repair
{
  border: 2px solid #ff4d4d;
  box-shadow: 0 0 12px rgba(255, 80, 80, 0.4);
}


.warning
{
  scale: 40%;
}


.repair-badge
{
  margin-top: 6px;
  display: inline-block;
  background: #ff4d4d;
  padding: 4px 10px;
  border-radius: 12px;
  font-size: 13px;
  font-weight: 600;
}



.add-btn {
  margin-top: 20px;
  padding: 14px 28px;
  border: none;
  border-radius: 40px;
  background: white;
  font-weight: 600;
  cursor: pointer;
  color: black;
}

</style>
