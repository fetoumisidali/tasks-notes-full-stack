<template>
    <UDashboardPanel>
        <template #header>
            <UDashboardNavbar toggle title="Tasks">
                <template #leading>
                    <UDashboardSidebarCollapse />
                </template>
                <template #right>
                    <UButton label="Create" />
                </template>
            </UDashboardNavbar>
        </template>
        <template #body>
            <main>
                <h1 class="text-2xl">Tasks</h1>
            </main>
        </template>
    </UDashboardPanel>

</template>

<script setup lang="ts">
definePageMeta({
    layout: 'dashboard',
})
useHead({
    title: 'Tasks'
})
</script>