<template>
  <div class="user-dashboard-bg">

  <div class="user-dashboard">

    <!-- LEFT: WEATHER PANEL -->
    <div class="weather-card">
      <div class="weather-top">
        <span class="weather-icon">☀️</span>
        <div class="temp">28°C</div>
      </div>

      <div class="weather-info">
        <div class="location">Rome, Italy</div>
        <div class="date">{{ today }}</div>
      </div>

      <div class="weather-details">
        <div>🌧 Rain: 12%</div>
        <div>💨 Wind: 9 km/h</div>
        <div>🌡 Humidity: 53%</div>
      </div>
    </div>

    <!-- RIGHT: ACTIVE WORKS -->
    <div class="works-card">
      <h2>Active Works Today</h2>

      <div v-if="activeWorks.length === 0" class="empty-text">
        No active works for today.
      </div>

      <!-- SCROLLABLE LIST -->
      <div class="work-list-scroll">
        <div
            class="work-row"
            v-for="work in activeWorks"
            :key="work.id"
        >
          <div class="work-info">
            <div class="type">{{ work.workType }}</div>
            <div class="sub">
              Parcel: {{ parcelName(work.parcelId) }}<br />
              Start: {{ formatTime(work.startTime) }}
            </div>
          </div>

          <button class="done-btn" @click="markDone(work.id)">
            Done
          </button>
        </div>
      </div>
    </div>


  </div>
  </div>
</template>


<script setup>
import { ref, onMounted } from "vue"
import api from "../api.js"


const today = new Date().toLocaleDateString("en-US", {
  year: "numeric",
  month: "long",
  day: "numeric"
})

/*    WORK DATA     */
const activeWorks = ref([])
const parcels = ref([])

async function loadUserDashboard()
{
  try
  {
    const [worksRes, parcelRes] = await Promise.all([
      api.get("/works/active"),
      api.get("/parcels")
    ])

    activeWorks.value = worksRes.data
    parcels.value = parcelRes.data

  }
  catch (err)
  {
    console.error("User dashboard load error:", err)
  }
}

function parcelName(id) {
  const p = parcels.value.find(x => x.id === id)
  return p ? p.name : "Unknown"
}

function formatTime(time)
{
  return time ? time.slice(0, 16).replace("T", " ") : "---"
}

async function markDone(id)
{
  try
  {
    await api.put(`/works/${id}/done`)
    activeWorks.value = activeWorks.value.filter(w => w.id !== id)
  } catch (err) {
    console.error("Mark done error:", err)
  }
}

onMounted(() => {
  loadUserDashboard()
})
</script>


<style scoped>

/* Background */
.user-dashboard-bg
{
  backdrop-filter: blur(18px);
  background: rgba(10, 26, 20, 0.18);
  padding: 25px;
  border-radius: 22px;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);

  height: 630px;
}
.user-dashboard
{
  width: 100%;
  display: grid;
  grid-template-columns: 1.3fr 2fr;
  gap: 30px;
  padding: 20px;
}

/* ------------------ WEATHER CARD ------------------ */
.weather-card
{
  backdrop-filter: blur(20px);
  background: rgba(255,255,255,0.12);
  border-radius: 22px;
  padding: 25px;
  color: white;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
  display: flex;
  flex-direction: column;
  gap: 20px;
  height: fit-content;
}

.weather-top
{
  display: flex;
  align-items: center;
  gap: 20px;
}

.weather-icon
{
  font-size: 70px;
}

.temp
{
  font-size: 64px;
  font-weight: bold;
}

.weather-info
{
  font-size: 18px;
  opacity: 0.9;
}

.weather-details
{
  margin-top: 10px;
  display: flex;
  flex-direction: column;
  gap: 6px;
  font-size: 16px;
  opacity: 0.9;
}

/* ------------------ WORKS CARD ------------------ */
.works-card
{
  backdrop-filter: blur(20px);
  background: rgba(255,255,255,0.12);
  border-radius: 22px;
  padding: 25px;
  color: white;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.works-card h2
{

  margin-bottom: 10px;
  font-size: 24px;
}

.empty-text
{
  opacity: 0.8;
  font-size: 16px;
}



.work-row
{
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: rgba(255,255,255,0.18);
  padding: 14px 18px;
  border-radius: 16px;
}

.work-info .type
{
  font-size: 18px;
  font-weight: bold;
}

.work-info .sub
{
  margin-top: 4px;
  font-size: 14px;
  opacity: 0.85;
}

.done-btn
{
  border: none;
  padding: 10px 16px;
  border-radius: 10px;
  background: rgba(76, 175, 80, 0.8);
  color: white;
  cursor: pointer;
  font-weight: bold;
  transition: 0.2s;
}

.work-list-scroll
{
  display: flex;
  flex-direction: column;
  gap: 14px;

  max-height: 400px;
  overflow-y: auto;

  padding-right: 8px;
}


.work-list-scroll::-webkit-scrollbar
{
  width: 6px;
}

.work-list-scroll::-webkit-scrollbar-thumb
{
  background: rgba(255,255,255,0.25);
  border-radius: 6px;
}

.work-list-scroll::-webkit-scrollbar-track
{
  background: transparent;
}


.done-btn:hover
{
  background: rgba(76, 175, 80, 1);
}
</style>
