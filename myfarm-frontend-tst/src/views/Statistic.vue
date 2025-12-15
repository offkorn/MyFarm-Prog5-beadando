<template>
  <div class="stats-wrapper" >

    <!-- MAIN GLASS PANEL -->
    <div class="glass-panel">

    <div class="grid-layout">

    </div>

    <div class="bottom-grid">

      <!-- CROP BREAKDOWN -->
      <div class="glass-card bottom-chart">
        <h2>Parcel Crop Breakdown</h2>
        <Bar :data="cropBreakdownData" :options="horizontalBarOptions" />
      </div>

      <!-- Work Type Breakdown -->
      <div class="glass-card bottom-chart">
        <h2>Work Type Breakdown</h2>
        <Bar :data="workTypeData" :options="barOptions" />
      </div>

    </div>
    </div>
  </div>

</template>


<script setup>
import { ref, onMounted } from "vue"
import { Bar } from "vue-chartjs"
import {
  Chart,
  BarElement,
  CategoryScale,
  LinearScale,
  Tooltip,
  Legend
} from "chart.js"

import api from "../api.js"

// Register Chart.js components
Chart.register(BarElement, CategoryScale, LinearScale, Tooltip, Legend)


const parcels = ref([])
const works = ref([])


const cropBreakdownData = ref({
  labels: [],
  datasets: []
})

const workTypeData = ref({
  labels: [],
  datasets: []
})



const whiteTicks = { color: "white" }

const horizontalBarOptions = {
  responsive: true,
  indexAxis: "y",
  plugins: { legend: { labels: whiteTicks } },
  scales: { x: { ticks: whiteTicks }, y: { ticks: whiteTicks } }
}

const barOptions = {
  responsive: true,
  plugins: { legend: { labels: whiteTicks } },
  scales: {
    x: { ticks: whiteTicks },
    y: { ticks: whiteTicks, beginAtZero: true }
  }
}


async function loadStatistics() {
  try {
    const [parcelRes, workRes] = await Promise.all([
      api.get("/parcels"),
      api.get("/works"),
    ])

    parcels.value = parcelRes.data
    works.value = workRes.data

    buildCropBreakdown()
    buildWorkTypeBreakdown()

  } catch (e) {
    console.error("Stats load error:", e)
  }
}


/* 1. Parcel Crop  */

function buildCropBreakdown()
{
  const cropCounts = {}

  parcels.value.forEach(p => {
    const crop = p.cropType || "Unknown"
    cropCounts[crop] = (cropCounts[crop] || 0) + 1
  })

  cropBreakdownData.value = {
    labels: Object.keys(cropCounts),
    datasets: [
      {
        label: "Parcels",
        data: Object.values(cropCounts),
        backgroundColor: [
          "rgba(86, 201, 72, 0.85)",
          "rgba(255, 206, 86, 0.85)",
          "rgba(255, 159, 64, 0.85)",
          "rgba(200, 200, 200, 0.85)",
          "rgba(54, 162, 235, 0.85)",
        ]
      }
    ]
  }
}

/* 2. Work Type */

function buildWorkTypeBreakdown()
{
  const typeCounts = {}

  works.value.forEach(w => {
    const type = w.workType || "Unknown"
    typeCounts[type] = (typeCounts[type] || 0) + 1
  })

  workTypeData.value = {
    labels: Object.keys(typeCounts),
    datasets: [
      {
        label: "Work Types",
        data: Object.values(typeCounts),
        backgroundColor: [
          "rgba(255, 99, 132, 0.85)",
          "rgba(54, 162, 235, 0.85)",
          "rgba(255, 206, 86, 0.85)",
          "rgba(75, 192, 192, 0.85)",
          "rgba(153, 102, 255, 0.85)",
        ]
      }
    ]
  }
}


onMounted(() => loadStatistics())

</script>



<style scoped>

.stats-wrapper
{
  width: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 40px;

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
  /*height: fit-content;*/
  height: 600px;
}

/*  GRID LAYOUT TOP  */
.grid-layout
{
  width: 90%;
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 20px;
}

/* LEFT COLUMN PANELS */
.left-col
{
  display: flex;
  flex-direction: column;
  gap: 20px;
}

/* RIGHT COLUMN PANELS */
.right-col
{
  display: flex;
  flex-direction: column;
}


.glass-card
{
  padding: 20px;
  border-radius: 20px;

  backdrop-filter: blur(14px);
  background: rgba(255,255,255,0.12);
  box-shadow: 0 0 30px rgba(0,0,0,0.25);
}

.glass-card h2
{
  color: white;
  margin-bottom: 15px;
  font-size: 20px;
}

/*  CHART BOX  */
.chart-box
{
  height: 380px; /* Compact charts */
}

.chart-box canvas
{
  max-height: 50% !important;
}


/*  LATEST WORKS  */
.latest-panel
{
  height: 580px;
}

.latest-list
{
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.latest-row
{
  display: flex;
  align-items: center;
  gap: 14px;
  background: rgba(255,255,255,0.25);
  padding: 12px 16px;
  border-radius: 14px;
}

.work-icon
{
  width: 30px;
}

.info .type
{
  font-weight: bold;
  color: white;
}

.info .sub
{
  font-size: 14px;
  opacity: 0.9;
  color: white;
}

/* BOTTOM GRID */
.bottom-grid
{
  width: 90%;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.bottom-chart
{
  height: 320px;
}

.bottom-chart canvas
{
  max-height: 100% !important;
}

</style>
