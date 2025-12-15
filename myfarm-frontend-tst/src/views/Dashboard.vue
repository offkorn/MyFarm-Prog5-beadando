<template>
  <div class="dashboard-bg">

    <div class="dashboard-grid">

      <!-- TOP STATS -->
      <div class="stats-row">
        <div class="stat-card">
          <img src="../assets/parcel_logo.png" class="icon"/>
          <p>{{ parcelCount }}</p>
        </div>

        <div class="stat-card">
          <img src="../assets/vehicle_logo.png" class="icon"/>
          <p>{{ vehicleCount }}</p>
        </div>

        <div class="stat-card">
          <img src="../assets/wrench_logo.png" class="icon"/>
          <p>{{ needRepair }}</p>
        </div>

        <div class="stat-card">
          <img src="../assets/works_logo.png" class="icon"/>
          <p>{{ activeWorks }}</p>
        </div>
      </div>

      <!-- WEATHER + STATS -->
      <div class="weather-card">

          <span class="weather-icon-sun">☀️</span>
          <span class="temp">30°</span>

        <div class="weather-details">
          <div>🌧 Rain: 12%</div>
          <div>💨 Wind: 9 km/h</div>
          <div>🌡 Humidity: 53%</div>
        </div>

      </div>

      <!-- RECENT WORKS -->
      <div class="recent-works">
        <h3>Recent Works</h3>

        <div
            class="work-item"
            v-for="work in recentWorks"
            :key="work.id"
        >
          <span>🚜 {{ work.workType }}</span>
          <div >
            {{ parcelName(work.parcelId) }}
          </div>
          <span>{{ work.startTime }}</span>
        </div>
      </div>


      <!-- REPAIR ALERT -->
      <div class="alert-card">
        <img src="../assets/warning_logo.svg" class="alert-icon"/>
        <p>{{ needRepair }} vehicles reported as needing repair</p>
      </div>

    </div>

  </div>
</template>



<script setup>
import { ref, onMounted } from "vue";
import api from "../api.js";

const parcelCount = ref(0);
const vehicleCount = ref(0);
const needRepair = ref(0);
const activeWorks = ref(0);

const recentWorks = ref([]);
const parcels = ref([]);

async function loadDashboard()
{
  try
  {
    const [parcelsRes, vehiclesRes, worksRes] = await Promise.all([
      api.get("/parcels"),
      api.get("/vehicles"),
      api.get("/works")
    ]);

    parcelCount.value = parcelsRes.data.length;
    vehicleCount.value = vehiclesRes.data.length;
    needRepair.value = vehiclesRes.data.filter(v => v.needRepair).length;
    activeWorks.value = worksRes.data.filter(w => !w.done).length;

    // 3 recent work
    recentWorks.value = worksRes.data.slice(0, 3);

    // store parcels
    parcels.value = parcelsRes.data;

  }
  catch (error)
  {
    console.error("Dashboard load error:", error);
  }
}

function parcelName(id)
{
  const p = parcels.value.find(x => x.id === id);
  return p ? p.name : "Unknown parcel";
}

onMounted(() => {
  loadDashboard();
});
</script>



<style scoped>

/* Background */
.dashboard-bg
{
  backdrop-filter: blur(18px);
  background: rgba(10, 26, 20, 0.18);
  padding: 25px;
  border-radius: 22px;
  box-shadow: 0 0 30px rgba(0,0,0,0.25);

}

/* Layout grid */
.dashboard-grid
{
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  grid-gap: 20px;
}

/* Glassmorphism card */
.stat-card,
.weather-card,
.recent-works,
.alert-card
{
  backdrop-filter: blur(10px);
  background: rgba(255, 255, 255, 0.15);
  border-radius: 20px;
  padding: 20px;
  color: white;
  box-shadow: 0 0 30px rgba(0,0,0,0.2);
}

/* Stat row */
.stats-row
{
  grid-column: span 4;
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.stat-card
{
  display: flex;
  gap: 15px;
  align-items: center;
  flex-direction: column;
}

.stat-card h3
{
  margin: 0;
  font-size: 18px;
  opacity: 0.9;
}

.stat-card p
{
  font-size: 26px;
  font-weight: bold;
  margin-top: 6px;
}

/* Weather card */
.weather-card
{
  grid-column: span 4;
  display: flex;
  align-items: center;
  gap: 0px;
}

.weather-details
{
  margin-top: 10px;
  margin-left: 240px;
  display: flex;
  flex-direction: row;
  gap: 56px;
  font-size: 16px;
  opacity: 0.9;
}

.weather-icon-sun
{
  font-size: 40px;
  padding-right: 20px;
}


.temp {
  font-size: 40px;
  font-weight: bold;
}

.weather-stats
{
  margin-top: 15px;
  display: flex;
  gap: 20px;
  font-size: 18px;
}

/* Recent works */
.recent-works
{
  grid-column: span 2;
}

.recent-works h3
{
  margin-bottom: 15px;
  font-size: 20px;
}

.work-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 12px;
  opacity: 0.9;
}

/* Alert card */
.alert-card
{
  grid-column: span 2;
  text-align: center;
}

.alert-icon
{
  font-size: 40px;

}

.icon
{
  width: 60px;
  height: 60px;
}
</style>
