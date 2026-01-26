output "service_hostname" {
  value = try(
    kubernetes_service.pedidos.status[0].load_balancer[0].ingress[0].hostname,
    "pending"
  )
  description = "O hostname público do LoadBalancer. Pode demorar alguns minutos para aparecer após o apply."
}

output "deployment_info" {
  value = {
    pedidos = {
      name     = kubernetes_deployment.app.metadata[0].name
      replicas = kubernetes_deployment.app.spec[0].replicas
    }
  }
  description = "Informações do deployment"
}