# batchbeam-webhooks

Webhook receiver for BatchBeam. Handles incoming events from Stripe and Resend and updates campaign and account state accordingly.

## Responsibilities

- Stripe — `checkout.session.completed`, `customer.subscription.updated`, `customer.subscription.deleted`
- Resend — delivery events: delivered, opened, bounced, complained, failed
- Hard bounces and spam complaints add the address to suppressions

See [ARCHITECTURE.md](https://github.com/batchbeam/.github/blob/main/ARCHITECTURE.md) for how this service fits into the full system.

## Getting started

See [DEVELOPERS.md](DEVELOPERS.md) for local setup.

## Contributing

See [CONTRIBUTING.md](https://github.com/batchbeam/.github/blob/main/CONTRIBUTING.md).

## License

Copyright (C) 2026 BatchBeam

Licensed under the [GNU Affero General Public License v3.0](LICENSE).
