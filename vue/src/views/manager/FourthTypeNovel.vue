<template>
    <CommonPage fetchUrl="/novels/first" type="历史小说" />
</template>

<script>
import CommonPage from '@/components/CommonPage.vue';

export default {
    name: 'FourthTypeNovel',
    components: {
        CommonPage
    }
}
</script>