<template>
    <UDashboardSidebar collapsible>
        <template #header="{ collapsed }">
            <h1 v-if="!collapsed" class="text-2xl mx-auto">Dashboard</h1>
            <UIcon v-else name="i-lucide-dashboard" class="size-5 text-primary mx-auto" />
        </template>
        <template #default="{ collapsed }">
            <UNavigationMenu :collapsed="collapsed" :items="items" orientation="vertical" />
        </template>

        <template #footer="{ collapsed }">
            <h1>Footer</h1>
        </template>
    </UDashboardSidebar>

</template>
<script lang="ts" setup>
import type { NavigationMenuItem } from '@nuxt/ui'
const items: NavigationMenuItem[] = [
    {
        label: 'Tasks',
        icon: 'i-lucide-network',
        to: '/tasks'
    },
    {
        label: 'Notes',
        icon: 'i-lucide-notebook-pen',
        to: '/notes'
    }
]
</script>