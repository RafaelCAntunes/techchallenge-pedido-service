resource "kubernetes_service" "pedidos" {
  metadata {
    name = "pedidos-service"
  }

  spec {
    selector = {
      app = "pedidos"
    }

    port {
      port        = 80
      target_port = 8080
    }

    type = "LoadBalancer"
  }
}