# Rate-Limiter-System-Design : Fixed Window Approach

The project implements a Fixed Window Rate Limiter using Java and Spring Boot.

The rate limiter restricts the number of requests a user can make within a fixed time window to prevent abuse and protect backend systems from overload.

Example:
* Limt: 5 requests
* Window size: 60 secs

If a user exceeds the allowed requests count wihin the current window, the request is rejected.

# Architecture
Client --> Controller --> Service --> In-memory Storage(HashMap)

# Algorithm

For each user:
1. Store:
   * Window start time
   * Request count
2. On every request:
   * Check if the current request belongs to same window
   * If yes:
       * Increment request count
       * Reject if limit exceeded
   * If window expired:
       * Reset count
       * Start new window








