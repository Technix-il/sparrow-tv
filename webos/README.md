# Sparrow TV for LG webOS

Build (CI does this on every release):
```bash
bash ../scripts/prepare-platforms.sh
npm install -g @webos-tools/cli
ares-package . -o ../dist
```
Produces `tv.sparrow.app_0.16.0_all.ipk`.

Install on TV (Developer Mode):
1. TV: LG Content Store → Developer Mode → sign in with LG Developer account → enable Dev Mode Status + Key Server.
2. PC: `ares-setup-device` (TV IP, port 9922, user `prisoner`), then `ares-novacom --device tv --getkey` (passphrase shown in Developer Mode app).
3. `ares-install --device tv tv.sparrow.app_0.16.0_all.ipk`
Note: Developer Mode expires after a limited time; extend it in the Developer Mode app.
