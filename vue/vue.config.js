const { defineConfig } = require('@vue/cli-service')
module.exports = defineConfig({
  transpileDependencies: true,
  devServer:{
    port: 7070,
    proxy: {
      '/api': {
        target: 'http://localhost:9099', // 目标服务器地址
        changeOrigin: true, // 更改请求的源头
        pathRewrite: { '^/api': '' }, // 重写路径
      }
    }
  },
  chainWebpack:config => {
    config.plugin('html')
      .tap(args => {
        args[0].title = '沙琪马阅读网'
        return args
      })
  }
})
