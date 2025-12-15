<template>
  <div class="works-wrapper">

    <div class="glass-panel">

      <!-- TOP BAR -->
      <div class="top-bar">

        <!-- SEARCH -->
        <div class="search-box">
          <input type="text" v-model="search" placeholder="Search work / parcel" />
          <img src="../assets/search_logo.svg" class="search-icon" />
        </div>

        <!-- WORK TYPE FILTER -->
        <div class="filter-container">
          <div class="filter-box" @click="dropdownType = !dropdownType">
            <span>{{ selectedWorkType }}</span>
            <img src="../assets/down_arrow_logo.svg" class="arrow"/>
          </div>

          <div v-if="dropdownType" class="dropdown-list">
            <div class="dropdown-item" @click="selectWorkType('All')">All</div>
            <div v-for="t in workTypes" :key="t" class="dropdown-item"
                 @click="selectWorkType(t)">
              {{ t }}
            </div>
          </div>
        </div>

        <!-- STATUS FILTER -->
        <div class="filter-container" v-if="role === 'ROLE_ADMIN'">
          <div class="filter-box" @click="dropdownStatus = !dropdownStatus">
            <span>{{ selectedStatus }}</span>
            <img src="../assets/down_arrow_logo.svg" class="arrow"/>
          </div>

          <div  v-if="dropdownStatus" class="dropdown-list">
            <div class="dropdown-item" @click="selectStatus('All')">All</div>
            <div class="dropdown-item" @click="selectStatus('Active')">Active</div>
            <div class="dropdown-item" @click="selectStatus('Done')">Done</div>
          </div>
        </div>

      </div>


      <!-- HEADER -->
      <div class="table-header">
        <div class="col">Start</div>
        <div class="col">End</div>
        <div class="col">Work</div>
        <div class="col">Parcel</div>
        <div class="col">Vehicle</div>
        <div class="col">Created</div>
        <div class="col">Done By</div>
        <div class="col">Status</div>
      </div>


      <!-- BODY -->
      <div class="table-body">

        <div
            v-for="w in filteredWorks"
            :key="w.id"
            class="table-row"
            @click="role === 'ROLE_USER' ? openUserPopup(w) : openEdit(w)">


        <!-- Start Time-->
          <div class="col">
            {{ formatDate(w.startTime) }}
          </div>


          <!-- End Time-->
          <div class="col">
            {{ formatDate(w.endTime) }}
          </div>

          <!-- Work -->
          <div class="col work-col">
            <span class="work-icon">⚙️</span>
            {{ w.workType }}
          </div>

          <!-- Parcel -->
          <div class="col">
            {{ parcelName(w.parcelId) }}
          </div>

          <!-- Vehicle -->
          <div class="col">
            {{ vehicleName(w.vehicleId) }}
          </div>

          <!-- Created -->
          <div class="col">
            {{ w.createdBy || 'Admin' }}
          </div>

          <!-- Done By -->
          <div class="col">
            {{ w.doneBy || '—' }}
          </div>

          <!-- Status -->
          <div class="col">
            <span :class="['status-badge', w.done ? 'done' : 'active']">
              {{ w.done ? 'Done' : 'Active' }}
            </span>
          </div>

        </div>

      </div>

    </div>


    <!-- ADD NEW WORK -->
    <button v-if="role === 'ROLE_ADMIN'" class="add-btn" @click="showAdd = true">
      + New Work
    </button>

    <AddNewWorkPopup
        v-if="showAdd"
        @close="showAdd = false"
        @saved="workAdded"
    />

    <EditWorkPopup
        v-if="showEdit"
        :work="selectedWork"
        @close="showEdit = false"
        @saved="loadWorks(); showEdit = false"
        @deleted="loadWorks(); showEdit = false"
    />

    <!-- Edit menu for only users -->
    <UserActionPopup
        v-if="showUserPopup"
        :title="'Work: ' + selectedWork.workType"
        message="Mark this work as done?"
        buttonText="Done"
        :onConfirm="markDone"
        @close="showUserPopup = false"
        @confirmed="loadWorks();"
    />


  </div>
</template>



<script setup>
import { ref, computed, onMounted } from "vue";
import axios from "../api";
import AddNewWorkPopup from "../components/AddNewWorkPopup.vue";
import EditWorkPopup from "../components/EditWorkPopup.vue";
import UserActionPopup from "../components/UserActionPopup.vue";

const showAdd = ref(false);
const role = localStorage.getItem("role");

// Data
const works = ref([]);
const vehicles = ref([]);
const parcels = ref([]);

// Filters
const search = ref("");
const selectedWorkType = ref("All");
const selectedStatus = ref("All");

// Dropdowns
const dropdownType = ref(false);
const dropdownStatus = ref(false);

const workTypes = [
  "Harvesting", "Cutting", "Seeding", "Cultivating", "Spraying", "Plowing"
];


async function loadWorks()
{
  const role = localStorage.getItem("role");

  let url = "/works";
  if (role === "ROLE_USER")
  {
    url = "/works/active";
  }

  const res = await axios.get(url);
  works.value = res.data;
}


async function loadVehicles() {
  vehicles.value = (await axios.get("/vehicles")).data;
}

async function loadParcels() {
  parcels.value = (await axios.get("/parcels")).data;
}

onMounted(async () => {
  await loadWorks();
  await loadVehicles();
  await loadParcels();
});

function selectWorkType(t) {
  selectedWorkType.value = t;
  dropdownType.value = false;
}

function selectStatus(s) {
  selectedStatus.value = s;
  dropdownStatus.value = false;
}

function parcelName(id) {
  const p = parcels.value.find(x => x.id === id);
  return p ? p.name : "—";
}

function vehicleName(id) {
  const v = vehicles.value.find(x => x.id === id);
  return v ? `${v.brand} ${v.model}` : "—";
}

const filteredWorks = computed(() =>
    works.value.filter(w => {

      const matchSearch =
          w.workType.toLowerCase().includes(search.value.toLowerCase()) ||
          parcelName(w.parcelId).toLowerCase().includes(search.value.toLowerCase());

      const matchType =
          selectedWorkType.value === "All" ||
          w.workType === selectedWorkType.value;

      const matchStatus =
          selectedStatus.value === "All" ||
          (selectedStatus.value === "Active" && !w.done) ||
          (selectedStatus.value === "Done" && w.done);

      return matchSearch && matchType && matchStatus;
    })
);

async function workAdded() {
  showAdd.value = false;
  await loadWorks();
}



const showEdit = ref(false);
const selectedWork = ref(null);

function openEdit(w) {
  selectedWork.value = w;
  showEdit.value = true;
}

const showUserPopup = ref(false)

function openUserPopup(work)
{
  selectedWork.value = work
  showUserPopup.value = true
}

async function markDone()
{
  await axios.put(`/works/${selectedWork.value.id}/done`)
  showUserPopup.value = false
  loadWorks()
}

// csak a dátumot adjuk vissza
function formatDate(dateString)
{
  if (!dateString) { return "—"; }

  return dateString.split("T")[0];
}


</script>



<style scoped>

/* WRAPPER */
.works-wrapper
{
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
}

/* MAIN GLASS PANEL */
.glass-panel
{
  width: 90%;
  backdrop-filter: blur(18px);
  background: rgba(10, 26, 20, 0.18);
  padding: 25px;
  border-radius: 22px;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
  display: flex;
  flex-direction: column;
  gap: 15px;
  max-height: calc(100vh - 180px);
}

/* TOP BAR */
.top-bar
{
  width: 100%;
  display: flex;
  gap: 15px;
  justify-content: flex-start;
  position: relative;
}

/* SEARCH BOX */
.search-box
{
  width: 240px;
  height: 40px;
  background: rgba(255,255,255,0.25);
  border-radius: 12px;
  position: relative;
  display: flex;
  align-items: center;
}

.search-box input
{
  width: 100%;
  padding-left: 14px;
  color: #222;
  font-size: 15px;
  background: transparent;
  border: none;
  outline: none;
}

.search-box input::placeholder
{
  color: white;
}

.search-icon
{
  position: absolute;
  right: 14px;
  width: 14px;
  filter: brightness(50);
}

/* FILTER */
.filter-container
{
  position: relative;
}

.filter-box
{
  height: 40px;
  padding: 0 14px;
  background: rgba(255,255,255,0.25);
  border-radius: 12px;
  color: #222;
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  font-size: 14px;
}

/* DROPDOWN */
.dropdown-list
{
  position: absolute;
  top: 46px;
  width: 140px;
  background: rgba(255,255,255,0.90);
  box-shadow: 0 0 18px rgba(0,0,0,0.25);
  border-radius: 14px;
  z-index: 20;
}

.dropdown-item
{
  padding: 10px 14px;
  cursor: pointer;
  color: #222;
  font-size: 14px;
}

.dropdown-item:hover
{
  background: rgba(0,0,0,0.1);
}

/* TABLE HEADER */
.table-header
{
  display: grid;
  grid-template-columns: 120px 120px 140px 120px 150px 120px 120px 90px;
  padding: 12px 20px;
  border-radius: 14px;
  background: rgba(0,0,0,0.20);
  color: #fff;
  font-weight: 600;
  font-size: 14px;
}

/* BODY */
.table-body
{
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

/* ROW */
.table-row
{
  display: grid;
  grid-template-columns: 120px 120px 140px 120px 150px 120px 120px 90px;
  background: rgba(255,255,255,0.85);
  padding: 12px 20px;
  border-radius: 16px;
  font-size: 14px;
  color: #222;
  align-items: center;
}

.work-col
{
  display: flex;
  gap: 6px;
  align-items: center;
}

.work-icon
{
  font-size: 18px;
}

/* STATUS BADGES */
.status-badge
{
  padding: 5px 10px;
  border-radius: 12px;
  font-weight: 600;
  font-size: 12px;
}

.status-badge.done
{
  background: #d4f7d4;
  color: #138a13;
}

.status-badge.active
{
  background: #ffe9b8;
  color: #c98200;
}

/* ADD BUTTON */
.add-btn
{
  margin-top: 20px;
  padding: 14px 28px;
  background: white;
  color: black;
  border-radius: 40px;
  border: none;
  cursor: pointer;
  font-weight: 600;
  font-size: 16px;
  box-shadow: 0 4px 16px rgba(0,0,0,0.25);
}

.add-btn:hover
{
  transform: scale(1.03);
}

</style>
