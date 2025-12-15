import { createRouter, createWebHistory } from 'vue-router';

const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: "/",
            component: () => import("./layouts/SideBarLayout.vue"),
            meta: { requiresAuth: true },
            children: [
                { path: "", component: () => import("./views/Dashboard.vue") },
                { path: "user-dashboard", component: () => import("./views/UserDashboard.vue") },
                { path: "parcels", component: () => import("./views/Parcel.vue") },
                { path: "vehicles", component: () => import("./views/Vehicle.vue") },
                { path: "works", component: () => import("./views/Work.vue") },
                { path: "statistics", component: () => import("./views/Statistic.vue") }
            ]

        },
        {
            path: "/login",
            component: () => import("./views/LoginPage.vue")
        }

    ]
})


router.beforeEach((to, from, next) => {
    const auth = localStorage.getItem("authHeader");
    const role = localStorage.getItem("role"); // ROLE_ADMIN vagy ROLE_USER

    // Nincs belépve - Login
    if (to.meta.requiresAuth && !auth)
    {
        return next("/login");
    }

    // Be van lépve, de root oldal jön ("/")
    if (to.path === "/")
    {
        if (role === "ROLE_USER")
        {
            return next("/user-dashboard");
        }
        if (role === "ROLE_ADMIN")
        {
            return next(); // menjen a normál dashboardra
        }
    }

    next();
});


export default router;
