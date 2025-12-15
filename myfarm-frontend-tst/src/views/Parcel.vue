<template>
  <div class="parcels-wrapper">

    <!-- MAIN GLASS PANEL -->
    <div class="glass-panel">

      <!-- TOP BAR -->
      <div class="top-bar">

        <!-- SEARCH -->
        <div class="search-box">
          <input type="text" v-model="search" placeholder="Search for parcels"/>
          <img src="../assets/search_logo.svg" class="search-icon"/>
        </div>

        <!-- FILTER -->
        <div class="filter-box" @click="toggleDropdown">
          <span>{{ selectedFilter }}</span>
          <img src="../assets/down_arrow_logo.svg" class="arrow"/>
        </div>

        <!-- DROPDOWN -->
        <div v-if="dropdownOpen" class="dropdown-list">
          <div class="dropdown-item" @click="selectFilter('All')">All</div>
          <div class="dropdown-item" @click="selectFilter('Grass')">Grass</div>
          <div class="dropdown-item" @click="selectFilter('Corn')">Corn</div>
          <div class="dropdown-item" @click="selectFilter('Wheat')">Wheat</div>
          <div class="dropdown-item" @click="selectFilter('Empty')">Empty</div>
        </div>

      </div>

      <!-- GRID -->
      <div class="parcel-grid">

        <div
            v-for="p in filteredParcels"
            :key="p.id"
            class="parcel-card"
            @click="role === 'ROLE_ADMIN' && openEdit(p)">

          <div class="icon-circle">
            <img src="../assets/grass_logo.svg"/>
          </div>

          <p class="type">{{ p.cropType }}</p>
          <p class="name">{{ p.name }}</p>
          <p class="hectare">{{ p.areaHa }} Ha</p>
          <p v-if="role === 'ROLE_ADMIN'" class="parcelId" >Parcel #{{ p.id }} </p>


        </div>

      </div>

    </div>

    <!-- ADD BUTTON -->
    <button v-if="role === 'ROLE_ADMIN'" class="add-btn" @click="showPopup = true" >
      + New Parcel
    </button>

    <!-- POPUPS -->
    <NewParcelPopup
        v-if="showPopup"
        @close="showPopup = false"
        @saved="parcelSaved"/>

    <EditParcelPopup
        v-if="showEdit"
        :parcel="selectedParcel"
        @close="showEdit = false"
        @saved="edited"
        @deleted="edited"/>

  </div>
</template>


<script setup>
import { ref, computed, onMounted } from "vue";
import axios from "../api";
import NewParcelPopup from "../components/NewParcelPopup.vue";
import EditParcelPopup from "../components/EditParcelPopup.vue";

const parcels = ref([]);
const search = ref("");
const selectedFilter = ref("All");
const dropdownOpen = ref(false);

const showPopup = ref(false);
const showEdit = ref(false);
const selectedParcel = ref(null);

const role = localStorage.getItem("role");

/* LOAD PARCELS */
async function loadParcels()
{
  const res = await axios.get("/parcels");
  parcels.value = res.data;
}

onMounted(() => loadParcels());

/* DROPDOWN */
function toggleDropdown() {
  dropdownOpen.value = !dropdownOpen.value;
}

function selectFilter(option) {
  selectedFilter.value = option;
  dropdownOpen.value = false;
}

/* FILTER + SEARCH */
const filteredParcels = computed(() => {
  return parcels.value.filter(p => {
    const matchesSearch =
        (p.name + " " + p.cropType).toLowerCase().includes(search.value.toLowerCase());

    const matchesFilter =
        selectedFilter.value === "All" ||
        p.cropType === selectedFilter.value;

    return matchesSearch && matchesFilter;
  });
});

/* SAVE NEW */
function parcelSaved()
{
  showPopup.value = false;
  loadParcels();
}

/* OPEN EDIT */
function openEdit(parcel)
{
  selectedParcel.value = parcel;
  showEdit.value = true;
}

function edited()
{
  showEdit.value = false;
  loadParcels();
}
</script>


<style scoped>   /*KOMPONENSBE TENNI MERT VEHICLE PAGE-EN IS UGYANEZ A STYLE VAN*/
.parcels-wrapper
{
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
}

/* TOP BAR */
.top-bar {
  width: 90%;
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 15px;
  position: relative;
}

/* ---------------- SEARCH ---------------- */
.search-box {
  width: 280px;
  height: 42px;
  position: relative;
  display: flex;
  align-items: center;

  background: rgba(255,255,255,0.20);
  backdrop-filter: blur(10px);
  border-radius: 12px;
}

.search-box input {
  width: 100%;
  padding-left: 15px;
  padding-right: 40px;
  background: transparent;
  border: none;
  outline: none;
  font-size: 16px;
  color: white;
}

.search-box input::placeholder {
  color: rgba(255,255,255,0.8);  /* ✔ fehér placeholder */
}

.search-icon {
  position: absolute;
  right: 12px;
  width: 18px;
  opacity: 0.8;
}

/* ---------------- FILTER DROPDOWN BUTTON ---------------- */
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

.filter-box .arrow
{
  width: 12px;
  opacity: 0.8;
}

/* ---------------- DROPDOWN LIST ---------------- */
.dropdown-list {
  position: absolute;
  top: 50px;
  right: 0;

  backdrop-filter: blur(12px);
  background: rgba(255,255,255,0.20);
  border-radius: 12px;
  padding: 8px 0;
  box-shadow: 0 0 20px rgba(0,0,0,0.3);

  width: 160px;
  z-index: 20;
}

.dropdown-item {
  padding: 10px 14px;
  font-size: 15px;
  color: white;
  cursor: pointer;
  transition: 0.2s;
}

.dropdown-item:hover {
  background: rgba(255,255,255,0.25);
}

/* MAIN GLASS PANEL */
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

/* GRID */
.parcel-grid {
  width: 100%;
  height: 100%;
  overflow-y: auto;
  padding-right: 10px;

  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  gap: 20px;
}

/* VEHICLE CARD */
.parcel-card {
  backdrop-filter: blur(15px);
  background: rgba(255,255,255,0.15);
  border-radius: 18px;
  padding: 20px;
  text-align: center;
  color: white;

  box-shadow: 0 0 20px rgba(0,0,0,0.15);
  transition: 0.2s ease;
}

.parcel-card:hover {
  background: rgba(255,255,255,0.25);
  transform: translateY(-4px);
}

/* ICON CIRCLE */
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

/* TEXTS */
.type { margin-top: 12px; font-size: 18px; }
.name { margin-top: 5px; font-size: 20px; font-weight: bold; }
.hectare { margin-top: 3px; opacity: 0.9; }
.parcelId { vertical-align: bottom; opacity: 0.9; color: tomato; font-style: italic}


/* ADD BUTTON FIXED BOTTOM */
.add-btn
{
  margin-top: 20px;
  padding: 14px 28px;

  border: none;
  border-radius: 40px;

  background: white;
  color: #1a1a1a;
  font-weight: 600;
  font-size: 16px;

  display: flex;
  align-items: center;
  gap: 12px;

  box-shadow: 0 4px 14px rgba(0,0,0,0.25);
  cursor: pointer;
  transition: 0.2s;
}

.add-btn:hover { transform: scale(1.04); }

</style>