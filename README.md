# Corex — early backend (archived)

This repository holds an **early version** of the Corex backend, from January 2026.
It is kept for history. It is **not** the system that runs today.

Corex is a peer-to-peer cross-border currency exchange platform for the
**Angola ↔ South Africa** corridor (AOA ↔ ZAR). It started as a WhatsApp
operation and a spreadsheet, and grew into a real product.

## Where the current system lives

Active development moved to a private repository. What changed since this code:

- **Instant-payment matching engine** — every order is paired with a partner
  payment rail (Multicaixa Express / KWiK on the AOA side, PayShap / RTC on the
  ZAR side). No instant rail on both ends, no order.
- **Three role-based worlds** — client, partner and operations, each with its own
  entry point, narrative and permissions.
- **Compliance as a gate** — KYC verification is enforced in the backend, not
  hidden in the UI; identity documents are stored masked.
- **No custody by design** — the platform never holds client money. Safety comes
  from collateral the partner posts; commissions accrue in a settlement ledger.
- Transaction state machine with automated timeouts, dispute handling, trust
  scoring and a full audit trail.

## Read the case study

The architecture, the decisions and screens of the running system:

**→ [dala.it.com](https://www.dala.it.com/)**
· [System architecture](https://www.dala.it.com/pages/architecture/architecture.html)

---

Built by [Jumilton Dala](https://www.dala.it.com/) — Cape Town · Angola.
