Question 1:

In Kubernetes, which command is used to run another command within an existing container?

- kubectl exec
- kubectl run
- kubectl apply
- kubectl attach

Question 2:

In Kubernetes architecture, which capability is exclusively provided by a Service object?

- Maintaining persistent network endpoints for dynamic pod groups
- Orchestrating pod placement based on node network thresholds
- Automating certificate rotation for TLS-secured infrastructure
- Executing network checks on worker node system components


Question 3:

When configuring a PodDisruption Budget in Kubernetes, which field ensures that a specified number of Pods remain available during voluntary node maintenance?

- voluntaryMin
- minAvailable
- minPods
- minReplicas


Question 4:

How many types of services are there in Kubernetes?

- Two
- Three
- Four
- Five


Oral Question 5:

What is the term for the process of automatically increasing or decreasing the number of instances based on demand?

- Vertical scaling
- Load balancing
- Horizontal scaling
- Server optimisation


Question 6:

How does the functionality of a NodePort Service in Kubernetes extend beyond that of a ClusterIP Service?

- While both provide a stable cluster-internal IP, NodePort also exposes the service on a fixed port on every cluster node, allowing external access
- The main difference is that NodePort Services do not assign a virtual IP and rely solely on the node ports for communication
- NodePort Services automatically provision a cloud load balancer to route traffic, which ClusterIP does not
- ClusterIP Services expose the service externally via a virtual IP, but NodePort uses the physical IPs of the Pods



Question 7:

In Kubernetes, which object is recommended for managing jobs that need to run multiple times according to a batch process?

- CronJob
- Deployment
- StatefulSet
- DaemonSet


Question 8:

In Kubernetes, what is a service called when it is created without a ClusterIP?

- Stateless Service
- Headless Service
- Anonymous Service
- Clusterless Service


Question 9:

Which software is widely used in Kubernetes environments for cloud-native storage orchestration?

- istio
- Rook
- Fluentd
- Prometheus


Question 10:

When managing authentication credentials in a Kubernetes cluster, which command initializes a dedicated object for securing this data?

- kubectl create configmap
- kubectl create secret
- kubectl create serviceaccount
- kubectl create token



Question 11:

In Kubernetes, what is Ephemeral Storage with respect to a Pod?

- A type of persistent storage that retains data across pod restarts
- Temporary storage assigned to a Pod, which is deleted when the Pod is removed
- Network attached storage used exclusively by the Pod
- A dedicated physical storage device attached to the node for Pod use


Question 12:

In the context of Cloud Native Security, what is the correct order for the 4C's framework?

- Cloud, Clusters, Containers, Code
- Code, Containers, Clusters, Cloud
- Clusters, Cloud, Containers, Code
- Code, Clusters, Containers, Cloud



Question 13:

What is the primary purpose of the Container Storage Interface (CSI) specification?

- To define a standard interface for container runtimes like Docker and CRI-O
- To provide a uniform API for container orchestrators to expose and manage storage from different vendors
- To secure communication between Kubernetes control plane components
- To specify image registry authentication for container platforms


Question 14:

Which open-source tool is specifically designed for assessing the security posture of Kubernetes clusters according to NSA and CISA guidelines?

- Falco
- CubeScape
- Aqua Security
- Sysdig Secure

Question 15:

In the context of Persistent Volume Claims (PVCs) in Kubernetes, what is the Manual Reclamation Policy typically recognised as?

- Retain
- Recycle
- Reclaim
- Release


Question 16:

What kubectl command changes the container image to 'nginx:mainline' for the nginx container in the webserver deployment without requiring recreation of the deployment?

- kubectl set image deployment/webserver nginx=nginx:mainline
- kubectl rollout restart deployment/webserver
- kubectl edit deployment/webserver
- kubectl patch deployment/webserver --type merge -p '{"spec": {"containers": [{"name":"nginx","image":"nginx:mainline"}]}}'


Question 17:

A DevOps team deploys a new microservice via a CI/CD pipeline. The deployment initially succeeds, but within minutes, the Pod enters a CrashLoopBackOff state. Deployment logs show the container started successfully before failing. What is the most probable cause?

The cluster's network policies are blocking egress traffic to external dependencies
The application encountered an unhandled exception during runtime initialization
The configured CPU limit is too low for the service's peak load
The container registry credentials expired during the deployment process


Question 18:

In a Pod, which Linux namespace do containers usually share?

User namespace
Network namespace
Mount namespace
UTS namespace


Question 19:

When updating a critical application with zero-downtime requirements, what is a defining feature of Blue-Green Deployment?

It maintains two parallel production environments and shifts all traffic instantly after validation, minimizing user impact.
It relies on-demand scaling to handle traffic spikes during updates, often using cloud auto-scaling groups.
It requires feature flags to toggle functionality incrementally without deploying separate environments.
It integrates directly with A/B testing frameworks to compare user engagement metrics in real-time.

question 20:

Which Kubernetes component interacts with the Container Runtime Interface (CRI)?

- Kubelet
- It was Proxy
- API Server
- Scheduler



Question 21:

In Kubernetes, which resource should you use to run a stateless web application that needs multiple replicas, rolling updates, and easy rollback support?

Pod
StatefulSet
Deployment
DaemonSet

Oral question 22:

In the Cloud Native Computing Foundation (CNCF) groups, how are conflicts typically resolved?

Through a majority decision by a central authority
By discussion and voting
By deferring to the project lead's decision
Through automated conflict resolution systems



Question 23:

In Kubernetes, which node-level agent directly monitors and enforces CPU/memory boundaries for containers based on Pod specifications?

kube-controller-manager
kubelet
cloud-controller-manager
Container Runtime Interface (CRI)



Question 24:

A contributor is organizing local meetups about cloud native security, mentoring new Envoy contributors, and presenting CNCF project benefits at industry panels. Which CNCF role do these activities exemplify?

CNCF Ambassador
CNCF Security TAG Lead
CNCF End User Awardee
CNCF Project Review Committee Member



Oral question 25:

Which tool is specifically designed for monitoring and managing costs in a Kubernetes environment, providing insights into spending and resource optimisation?

CubeCost
Prometheus
Grafana
Helm

Oral question 26:

Which Cloud Native Computing Foundation (CNCF) project is specifically designed to provide GitOps-based continuous delivery for Kubernetes workloads?

Prometheus
Envoy
Argo CD
Fluent Bit


Question 27:

In telemetry, which entity is primarily used to record and analyse the path that a request takes through various services in a distributed system?

Logs
Metrics
Traces
Events

Oral question 28:

What action does Kubernetes take after evicting pods from an unreachable node?

A replacement pod is started on another healthy node
The pod is permanently deleted without replacement
The pod remains stuck in a terminating state
The pod is simply marked as failed on the old node


Oral question 29:

When deploying a healthcare application on Kubernetes, which resource should host encrypted patient IDs to comply with HIPAA regulations?

PersistentVolume
Secret
Config Map
Label


Question 30:

How long does the Kubernetes Node Controller wait by default before evicting pods from a node that becomes unreachable?

10 minutes
2 minutes
5 minutes
1 minute

Question 31:

In a Kubernetes cluster, Secrets are stored in etcd. What is the default transformation applied to the data of a data Secret before it is stored?

AES-256 encryption
Gzip compression
Base64 encoding
UTF-16 encoding

Question 32:

A Kubernetes pod is experiencing ImagePullBackOff errors after a deployment. What should be the initial step to diagnose the root cause?

Check network connectivity to the container registry from the node
Inspect the image name and tag in the pod specification for errors
Increase the resource limits for the pod to allow more time for image pulling
Restart the container runtime on the affected worker nodes



Question 33:

Which kubectl command is used to generate a new Kubernetes resource for storing confidential information?

kubectl create configmap
kubectl create token
kubectl base64 secret
kubectl create secret

Question 34:

Which kubectl command would you use to apply the configurations from a manifest.yaml file to create or update resources in a Kubernetes cluster?

kubectl create -f manifest.yaml
kubectl apply -f manifest.yaml
kubectl set -f manifest.yaml
kubectl init -f manifest.yaml


Question 35:

How does KEDA enable event-driven autoscaling in Kubernetes, and what custom resource does it utilise for this purpose?

By managing node health, using NodeScaler
By handling storage demands, using StorageScaler
By scaling applications based on external metrics, using ScaledObjects
By monitoring cluster performance, using PerformanceScaler


Question 36:

In a multi-container Pod named 'web-app' with containers 'nginx' and 'app-logger', which kubectl command retrieves logs exclusively from the 'app-logger' container?

kubectl logs web-app --target app-logger
kubectl logs web-app --container app-logger
kubectl logs web-app --pod-container nginx
kubectl logs web-app --component app-logger


Question 37:

Which Kubernetes components must be configured to allow HorizontalPodAutoscaler to scale pods based on custom application metrics?

kube-scheduler and etcd for metric storage
kube-controller-manager with custom metrics API
Prometheus server with prometheus-adapter
kubelet integrated with cAdvisor for pod metrics




Question 38:

When using kubectl apply in Kubernetes, what is a potential drawback related to tracking the state of resources?

kubectl apply always ensures perfect tracking, so no drawbacks are associated
If you remove resources from the applied manifest, kubectl apply may not track them and can inadvertently delete those resources
kubectl apply tracks resources accurately, but it doesn't work with custom resource definitions (CRDS)
The tracking behavior of kubectl apply depends on the Kubernetes version and cannot be relied upon



Question 39:

Which of the following is a component of the Kubernetes Control Plane?

Helm
kube Proxy
Cloud-controller-manager
Container Runtime

question 40:

What is Helm in the context of Kubernetes?

A visualization tool for Kubernetes resources
A performance monitoring solution for containers
A package manager that simplifies deployment of applications in Kubernetes
A network policy editor for Kubernetes clusters

Question 41:

Which of the following represents the correct hierarchical workflow of components in a Kubernetes environment?

- Nodes, Clusters, Pods, Containers
- Pods, Containers, Nodes, Clusters
- Clusters, Nodes, Pods, Containers
- Containers, Pods, Nodes, Clusters


Question 42:

In Helm, which command is utilized for removing a release from the cluster?

helm uninstall <release>
helm purge <release>
helm delete <release>
helm destroy <release>


Question 43:

In Kubernetes, how do labels and selectors relate to each other when identifying objects?

- Labels and selectors are identical metadata fields stored on each object
- Labels define network policies, while selectors are only used by Services
- Labels are key-value tags on objects, and selectors are queries that match objects based on those labels
- Labels are applied only to nodes, while selectors are applied only to pods

Oral question 44:

In Kubernetes NetworkPolicies, which pair of directions does the PolicyTypes field explicitly support for rule enforcement?

http and https
node and pod
ingress and egress
internal and external



Question 45:

A financial services firm needs to run its trading application Pods exclusively on nodes labeled with 'tier: high-performance'. What is the most direct method to enforce this requirement?

- Use nodeSelector in the Pod template with the label 'tier: high-performance'
- Implement a NetworkPolicy to restrict traffic to high-performance nodes
- Use a StatefulSet to ensure Pods are placed on stable nodes
- Configure a HorizontalPodAutoscaler to scale based on node performance metrics


Question 46:

How does the Container Network Interface (CNI) in Kubernetes relate to Network Policies?

The CNI is responsible for implementing the rules defined in Network Policies
Network Policies are used to configure the CNI plugins
The CNI replaces the need for Network Policies in Kubernetes
Network Policies manage storage networking, independent of CNI



Question 47:

In the context of Kubernetes Pod Security Standards, which sequence progresses from the lowest to highest security enforcement?

Privileged, Baseline, Restricted
Restricted, Privileged, Baseline
Baseline, Restricted, Privileged
Restricted, Baseline, Privileged


Question 48:

In Kubernetes, which API extension mechanism allows developers to define and use their own, custom resource types, effectively extending the Kubernetes API?

API Aggregation Layer
CustomResource Definition (CRD)
ExtendedAPIResource
Kubernetes Resource Extension (KRE)



Question 49:

In Kubernetes security, what differentiates Security Contexts from Security Policies (Like PodSecurityPolicies or Kyverno) in terms of their scope and focus?

Security Contexts operate at the container runtime level, while Security Policies work at the cluster control plane level.
Security Policies are designed for individual containers, whereas Security Contexts apply to entire pods.
Security Contexts provide more fine-grained control over network policies compared to Security Policies.
Security Policies primarily focus on container resource limits, while Security Contexts handle pod-level access control.


Question 50:

What are CloudEvents in the context of cloud computing?

A service provided by cloud providers for managing virtual events
A set of standards for describing event data in a common way
Cloud-based storage solutions for event-driven applications
Network protocols used for inter-cloud communication

Question 51:
In Kubernetes, which API resource is designed for storing non-sensitive key-value configuration data?

ConfigMap
PersistentVolume
Label
Secret


Oral question 52:

To achieve consistent DNS naming for pods managed by a StatefulSet in Kubernetes, what additional Kubernetes resource should you use?

ConfigMap
Ingress Controller
Headless Service
Horizontal Pod Autoscaler


Oral question 53:

As a Site Reliability Engineer (SRE), which task would typically fall under your purview, especially in the context of ensuring system reliability?

- Configuring network topology for cloud infrastructure
- Implementing and fine-tuning thresholds and alerts for monitoring system health
- Developing frontend interfaces for cloud-native applications
- Conducting market research to inform product development


Oral question 54:

Which cloud-native tools enable Kubernetes clusters to be automatically synchronised with Git repositories?

- Jenkins X & Ansible
- Helm & Git
- Argo CD & Flux
- Istio & Cilium

Question 55:

Which statement is true about Ingress in Kubernetes in relation to the routing of traffic?

- Ingress can only route traffic based on the URL path
- Ingress is incapable of providing TLS termination
- Ingress routes external HTTP and HTTPS traffic to services within the cluster
- Ingress is primarily used for internal cluster communications



Oral question 56:

What are the default namespaces in a Kubernetes installation?

- default, kube-system, kube-public, kube-node-lease
- default, kube-system, kube-node, kube-config
- kube-system, kube-public, kube-services, kube-node-lease
- default, kube-controller, kube-scheduler, kube-node-lease

Oral question 57:

When executing 'kubectl port-forward pod/my-app 8080:80', which mechanism handles the traffic routing between your local machine and the pod?

- Direct TCP tunnel via the Kubernetes API server
- ClusterIP service dynamically created on port 8080
- Ingress controller mapping localhost to pod IP
- DaemonSet proxying requests through worker nodes


Oral question 58:

In the context of Kubernetes, which component on a node is responsible for running containers as specified in the Pod definitions?

It was the Scheduler
Kubelet
Container Runtime
API Server


Question 59:

In Kubernetes, which entity acts as the basic executable unit that encapsulates shared resources for containerized applications?

A cluster coordinating multiple worker machines
A namespace segmenting resources for access control
A service providing stable network access
A pod hosting one or more containers with common storage and networking


Oral question 60:

In Kubernetes, which probe is specifically used to automatically restart a container if it becomes unresponsive during operation?

- liveness Probe
- readiness Probe
- startupProbe
- resourceQuota




Question 61:

Within a Kubernetes cluster, which RBAC mechanism is specifically designed to link a set of permissions (defined in a Role) to a particular subject (like a service account) in a single namespace?

- RoleBinding
- Cluster RoleBinding
- Under Security Policy
- Resource Quota

Oral question 62:

To schedule a pod only on nodes labeled with 'environment: production', which pod spec configuration is correct?

- Add a nodeSelector field under spec with environment: production
- Add a nodeSelector field under metadata with environment: production
- Add a toleration for a taint with key 'environment' and value 'production'
- Add a label to the pod with environment: production



Question 63:

Which of these options is a Service Mesh implementation specifically designed for Kubernetes, known for its simplicity and ease of use?

- Left
- Helm
- Kubernetes Dashboard
- Knative


Oral question 64:

In Kubernetes, how would you enable data sharing between different cronjobs running at various times?

- ConfigMap
- Secret
- Persistent Volume Claim (PVC)
- Job Controller














