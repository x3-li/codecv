## Question 1

In Kubernetes, which command is used to run another command within an existing container?

- A. kubectl exec
- B. kubectl run
- C. kubectl apply
- D. kubectl attach

## Question 2

In Kubernetes architecture, which capability is exclusively provided by a Service object?

- A. Maintaining persistent network endpoints for dynamic pod groups
- B. Orchestrating pod placement based on node network thresholds
- C. Automating certificate rotation for TLS-secured infrastructure
- D. Executing network checks on worker node system components

## Question 3

When configuring a PodDisruption Budget in Kubernetes, which field ensures that a specified number of Pods remain available during voluntary node maintenance?

- A. voluntaryMin
- B. minAvailable
- C. minPods
- D. minReplicas

## Question 4

How many types of services are there in Kubernetes?

- A. Two
- B. Three
- C. Four
- D. Five

## Question 5 (Oral)

What is the term for the process of automatically increasing or decreasing the number of instances based on demand?

- A. Vertical scaling
- B. Load balancing
- C. Horizontal scaling
- D. Server optimisation

## Question 6

How does the functionality of a NodePort Service in Kubernetes extend beyond that of a ClusterIP Service?

- A. While both provide a stable cluster-internal IP, NodePort also exposes the service on a fixed port on every cluster node, allowing external access
- B. The main difference is that NodePort Services do not assign a virtual IP and rely solely on the node ports for communication
- C. NodePort Services automatically provision a cloud load balancer to route traffic, which ClusterIP does not
- D. ClusterIP Services expose the service externally via a virtual IP, but NodePort uses the physical IPs of the Pods

## Question 7

In Kubernetes, which object is recommended for managing jobs that need to run multiple times according to a batch process?

- A. CronJob
- B. Deployment
- C. StatefulSet
- D. DaemonSet

## Question 8

In Kubernetes, what is a service called when it is created without a ClusterIP?

- A. Stateless Service
- B. Headless Service
- C. Anonymous Service
- D. Clusterless Service

## Question 9

Which software is widely used in Kubernetes environments for cloud-native storage orchestration?

- A. istio
- B. Rook
- C. Fluentd
- D. Prometheus

## Question 10

When managing authentication credentials in a Kubernetes cluster, which command initializes a dedicated object for securing this data?

- A. kubectl create configmap
- B. kubectl create secret
- C. kubectl create serviceaccount
- D. kubectl create token

## Question 11

In Kubernetes, what is Ephemeral Storage with respect to a Pod?

- A. A type of persistent storage that retains data across pod restarts
- B. Temporary storage assigned to a Pod, which is deleted when the Pod is removed
- C. Network attached storage used exclusively by the Pod
- D. A dedicated physical storage device attached to the node for Pod use

## Question 12

In the context of Cloud Native Security, what is the correct order for the 4C's framework?

- A. Cloud, Clusters, Containers, Code
- B. Code, Containers, Clusters, Cloud
- C. Clusters, Cloud, Containers, Code
- D. Code, Clusters, Containers, Cloud

## Question 13

What is the primary purpose of the Container Storage Interface (CSI) specification?

- A. To define a standard interface for container runtimes like Docker and CRI-O
- B. To provide a uniform API for container orchestrators to expose and manage storage from different vendors
- C. To secure communication between Kubernetes control plane components
- D. To specify image registry authentication for container platforms

## Question 14

Which open-source tool is specifically designed for assessing the security posture of Kubernetes clusters according to NSA and CISA guidelines?

- A. Falco
- B. CubeScape
- C. Aqua Security
- D. Sysdig Secure

## Question 15

In the context of Persistent Volume Claims (PVCs) in Kubernetes, what is the Manual Reclamation Policy typically recognised as?

- A. Retain
- B. Recycle
- C. Reclaim
- D. Release

## Question 16

What kubectl command changes the container image to 'nginx:mainline' for the nginx container in the webserver deployment without requiring recreation of the deployment?

- A. kubectl set image deployment/webserver nginx=nginx:mainline
- B. kubectl rollout restart deployment/webserver
- C. kubectl edit deployment/webserver
- D. kubectl patch deployment/webserver --type merge -p '{"spec": {"containers": [{"name":"nginx","image":"nginx:mainline"}]}}'

## Question 17

A DevOps team deploys a new microservice via a CI/CD pipeline. The deployment initially succeeds, but within minutes, the Pod enters a CrashLoopBackOff state. Deployment logs show the container started successfully before failing. What is the most probable cause?

- A. The cluster's network policies are blocking egress traffic to external dependencies
- B. The application encountered an unhandled exception during runtime initialization
- C. The configured CPU limit is too low for the service's peak load
- D. The container registry credentials expired during the deployment process

## Question 18

In a Pod, which Linux namespace do containers usually share?

- A. User namespace
- B. Network namespace
- C. Mount namespace
- D. UTS namespace

## Question 19

When updating a critical application with zero-downtime requirements, what is a defining feature of Blue-Green Deployment?

- A. It maintains two parallel production environments and shifts all traffic instantly after validation, minimizing user impact.
- B. It relies on-demand scaling to handle traffic spikes during updates, often using cloud auto-scaling groups.
- C. It requires feature flags to toggle functionality incrementally without deploying separate environments.
- D. It integrates directly with A/B testing frameworks to compare user engagement metrics in real-time.

## Question 20

Which Kubernetes component interacts with the Container Runtime Interface (CRI)?

- A. Kubelet
- B. It was Proxy
- C. API Server
- D. Scheduler

## Question 21

In Kubernetes, which resource should you use to run a stateless web application that needs multiple replicas, rolling updates, and easy rollback support?

- A. Pod
- B. StatefulSet
- C. Deployment
- D. DaemonSet

## Question 22 (Oral)

In the Cloud Native Computing Foundation (CNCF) groups, how are conflicts typically resolved?

- A. Through a majority decision by a central authority
- B. By discussion and voting
- C. By deferring to the project lead's decision
- D. Through automated conflict resolution systems

## Question 23

In Kubernetes, which node-level agent directly monitors and enforces CPU/memory boundaries for containers based on Pod specifications?

- A. kube-controller-manager
- B. kubelet
- C. cloud-controller-manager
- D. Container Runtime Interface (CRI)

## Question 24

A contributor is organizing local meetups about cloud native security, mentoring new Envoy contributors, and presenting CNCF project benefits at industry panels. Which CNCF role do these activities exemplify?

- A. CNCF Ambassador
- B. CNCF Security TAG Lead
- C. CNCF End User Awardee
- D. CNCF Project Review Committee Member

## Question 25 (Oral)

Which tool is specifically designed for monitoring and managing costs in a Kubernetes environment, providing insights into spending and resource optimisation?

- A. CubeCost
- B. Prometheus
- C. Grafana
- D. Helm

## Question 26 (Oral)

Which Cloud Native Computing Foundation (CNCF) project is specifically designed to provide GitOps-based continuous delivery for Kubernetes workloads?

- A. Prometheus
- B. Envoy
- C. Argo CD
- D. Fluent Bit

## Question 27

In telemetry, which entity is primarily used to record and analyse the path that a request takes through various services in a distributed system?

- A. Logs
- B. Metrics
- C. Traces
- D. Events

## Question 28 (Oral)

What action does Kubernetes take after evicting pods from an unreachable node?

- A. A replacement pod is started on another healthy node
- B. The pod is permanently deleted without replacement
- C. The pod remains stuck in a terminating state
- D. The pod is simply marked as failed on the old node

## Question 29 (Oral)

When deploying a healthcare application on Kubernetes, which resource should host encrypted patient IDs to comply with HIPAA regulations?

- A. PersistentVolume
- B. Secret
- C. Config Map
- D. Label

## Question 30

How long does the Kubernetes Node Controller wait by default before evicting pods from a node that becomes unreachable?

- A. 10 minutes
- B. 2 minutes
- C. 5 minutes
- D. 1 minute

## Question 31

In a Kubernetes cluster, Secrets are stored in etcd. What is the default transformation applied to the data of a data Secret before it is stored?

- A. AES-256 encryption
- B. Gzip compression
- C. Base64 encoding
- D. UTF-16 encoding

## Question 32

A Kubernetes pod is experiencing ImagePullBackOff errors after a deployment. What should be the initial step to diagnose the root cause?

- A. Check network connectivity to the container registry from the node
- B. Inspect the image name and tag in the pod specification for errors
- C. Increase the resource limits for the pod to allow more time for image pulling
- D. Restart the container runtime on the affected worker nodes

## Question 33

Which kubectl command is used to generate a new Kubernetes resource for storing confidential information?

- A. kubectl create configmap
- B. kubectl create token
- C. kubectl base64 secret
- D. kubectl create secret

## Question 34

Which kubectl command would you use to apply the configurations from a manifest.yaml file to create or update resources in a Kubernetes cluster?

- A. kubectl create -f manifest.yaml
- B. kubectl apply -f manifest.yaml
- C. kubectl set -f manifest.yaml
- D. kubectl init -f manifest.yaml

## Question 35

How does KEDA enable event-driven autoscaling in Kubernetes, and what custom resource does it utilise for this purpose?

- A. By managing node health, using NodeScaler
- B. By handling storage demands, using StorageScaler
- C. By scaling applications based on external metrics, using ScaledObjects
- D. By monitoring cluster performance, using PerformanceScaler

## Question 36

In a multi-container Pod named 'web-app' with containers 'nginx' and 'app-logger', which kubectl command retrieves logs exclusively from the 'app-logger' container?

- A. kubectl logs web-app --target app-logger
- B. kubectl logs web-app --container app-logger
- C. kubectl logs web-app --pod-container nginx
- D. kubectl logs web-app --component app-logger

## Question 37

Which Kubernetes components must be configured to allow HorizontalPodAutoscaler to scale pods based on custom application metrics?

- A. kube-scheduler and etcd for metric storage
- B. kube-controller-manager with custom metrics API
- C. Prometheus server with prometheus-adapter
- D. kubelet integrated with cAdvisor for pod metrics

## Question 38

When using kubectl apply in Kubernetes, what is a potential drawback related to tracking the state of resources?

- A. kubectl apply always ensures perfect tracking, so no drawbacks are associated
- B. If you remove resources from the applied manifest, kubectl apply may not track them and can inadvertently delete those resources
- C. kubectl apply tracks resources accurately, but it doesn't work with custom resource definitions (CRDS)
- D. The tracking behavior of kubectl apply depends on the Kubernetes version and cannot be relied upon

## Question 39

Which of the following is a component of the Kubernetes Control Plane?

- A. Helm
- B. kube Proxy
- C. Cloud-controller-manager
- D. Container Runtime

## Question 40

What is Helm in the context of Kubernetes?

- A. A visualization tool for Kubernetes resources
- B. A performance monitoring solution for containers
- C. A package manager that simplifies deployment of applications in Kubernetes
- D. A network policy editor for Kubernetes clusters

## Question 41

Which of the following represents the correct hierarchical workflow of components in a Kubernetes environment?

- A. Nodes, Clusters, Pods, Containers
- B. Pods, Containers, Nodes, Clusters
- C. Clusters, Nodes, Pods, Containers
- D. Containers, Pods, Nodes, Clusters

## Question 42

In Helm, which command is utilized for removing a release from the cluster?

- A. helm uninstall <release>
- B. helm purge <release>
- C. helm delete <release>
- D. helm destroy <release>

## Question 43

In Kubernetes, how do labels and selectors relate to each other when identifying objects?

- A. Labels and selectors are identical metadata fields stored on each object
- B. Labels define network policies, while selectors are only used by Services
- C. Labels are key-value tags on objects, and selectors are queries that match objects based on those labels
- D. Labels are applied only to nodes, while selectors are applied only to pods

## Question 44 (Oral)

In Kubernetes NetworkPolicies, which pair of directions does the PolicyTypes field explicitly support for rule enforcement?

- A. http and https
- B. node and pod
- C. ingress and egress
- D. internal and external

## Question 45

A financial services firm needs to run its trading application Pods exclusively on nodes labeled with 'tier: high-performance'. What is the most direct method to enforce this requirement?

- A. Use nodeSelector in the Pod template with the label 'tier: high-performance'
- B. Implement a NetworkPolicy to restrict traffic to high-performance nodes
- C. Use a StatefulSet to ensure Pods are placed on stable nodes
- D. Configure a HorizontalPodAutoscaler to scale based on node performance metrics

## Question 46

How does the Container Network Interface (CNI) in Kubernetes relate to Network Policies?

- A. The CNI is responsible for implementing the rules defined in Network Policies
- B. Network Policies are used to configure the CNI plugins
- C. The CNI replaces the need for Network Policies in Kubernetes
- D. Network Policies manage storage networking, independent of CNI

## Question 47

In the context of Kubernetes Pod Security Standards, which sequence progresses from the lowest to highest security enforcement?

- A. Privileged, Baseline, Restricted
- B. Restricted, Privileged, Baseline
- C. Baseline, Restricted, Privileged
- D. Restricted, Baseline, Privileged

## Question 48

In Kubernetes, which API extension mechanism allows developers to define and use their own, custom resource types, effectively extending the Kubernetes API?

- A. API Aggregation Layer
- B. CustomResource Definition (CRD)
- C. ExtendedAPIResource
- D. Kubernetes Resource Extension (KRE)

## Question 49

In Kubernetes security, what differentiates Security Contexts from Security Policies (Like PodSecurityPolicies or Kyverno) in terms of their scope and focus?

- A. Security Contexts operate at the container runtime level, while Security Policies work at the cluster control plane level.
- B. Security Policies are designed for individual containers, whereas Security Contexts apply to entire pods.
- C. Security Contexts provide more fine-grained control over network policies compared to Security Policies.
- D. Security Policies primarily focus on container resource limits, while Security Contexts handle pod-level access control.

## Question 50

What are CloudEvents in the context of cloud computing?

- A. A service provided by cloud providers for managing virtual events
- B. A set of standards for describing event data in a common way
- C. Cloud-based storage solutions for event-driven applications
- D. Network protocols used for inter-cloud communication

## Question 51

In Kubernetes, which API resource is designed for storing non-sensitive key-value configuration data?

- A. ConfigMap
- B. PersistentVolume
- C. Label
- D. Secret

## Question 52 (Oral)

To achieve consistent DNS naming for pods managed by a StatefulSet in Kubernetes, what additional Kubernetes resource should you use?

- A. ConfigMap
- B. Ingress Controller
- C. Headless Service
- D. Horizontal Pod Autoscaler

## Question 53 (Oral)

As a Site Reliability Engineer (SRE), which task would typically fall under your purview, especially in the context of ensuring system reliability?

- A. Configuring network topology for cloud infrastructure
- B. Implementing and fine-tuning thresholds and alerts for monitoring system health
- C. Developing frontend interfaces for cloud-native applications
- D. Conducting market research to inform product development

## Question 54 (Oral)

Which cloud-native tools enable Kubernetes clusters to be automatically synchronised with Git repositories?

- A. Jenkins X & Ansible
- B. Helm & Git
- C. Argo CD & Flux
- D. Istio & Cilium

## Question 55

Which statement is true about Ingress in Kubernetes in relation to the routing of traffic?

- A. Ingress can only route traffic based on the URL path
- B. Ingress is incapable of providing TLS termination
- C. Ingress routes external HTTP and HTTPS traffic to services within the cluster
- D. Ingress is primarily used for internal cluster communications

## Question 56 (Oral)

What are the default namespaces in a Kubernetes installation?

- A. default, kube-system, kube-public, kube-node-lease
- B. default, kube-system, kube-node, kube-config
- C. kube-system, kube-public, kube-services, kube-node-lease
- D. default, kube-controller, kube-scheduler, kube-node-lease

## Question 57 (Oral)

When executing 'kubectl port-forward pod/my-app 8080:80', which mechanism handles the traffic routing between your local machine and the pod?

- A. Direct TCP tunnel via the Kubernetes API server
- B. ClusterIP service dynamically created on port 8080
- C. Ingress controller mapping localhost to pod IP
- D. DaemonSet proxying requests through worker nodes

## Question 58 (Oral)

In the context of Kubernetes, which component on a node is responsible for running containers as specified in the Pod definitions?

- A. It was the Scheduler
- B. Kubelet
- C. Container Runtime
- D. API Server

## Question 59

In Kubernetes, which entity acts as the basic executable unit that encapsulates shared resources for containerized applications?

- A. A cluster coordinating multiple worker machines
- B. A namespace segmenting resources for access control
- C. A service providing stable network access
- D. A pod hosting one or more containers with common storage and networking

## Question 60 (Oral)

In Kubernetes, which probe is specifically used to automatically restart a container if it becomes unresponsive during operation?

- A. liveness Probe
- B. readiness Probe
- C. startupProbe
- D. resourceQuota

## Question 61

Within a Kubernetes cluster, which RBAC mechanism is specifically designed to link a set of permissions (defined in a Role) to a particular subject (like a service account) in a single namespace?

- A. RoleBinding
- B. Cluster RoleBinding
- C. Under Security Policy
- D. Resource Quota

## Question 62 (Oral)

To schedule a pod only on nodes labeled with 'environment: production', which pod spec configuration is correct?

- A. Add a nodeSelector field under spec with environment: production
- B. Add a nodeSelector field under metadata with environment: production
- C. Add a toleration for a taint with key 'environment' and value 'production'
- D. Add a label to the pod with environment: production

## Question 63

Which of these options is a Service Mesh implementation specifically designed for Kubernetes, known for its simplicity and ease of use?

- A. Left
- B. Helm
- C. Kubernetes Dashboard
- D. Knative

## Question 64 (Oral)

In Kubernetes, how would you enable data sharing between different cronjobs running at various times?

- A. ConfigMap
- B. Secret
- C. Persistent Volume Claim (PVC)
- D. Job Controller
