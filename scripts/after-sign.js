// Ad-hoc sign the macOS app so Gatekeeper does not report it as "damaged".
// We have no Apple Developer ID yet (identity: null), and an unsigned
// arm64 Electron app downloaded from the internet is blocked with
// '"Sparrow TV.app" is damaged and can't be opened'.
// An ad-hoc signature (codesign --sign -) fixes that; users may still
// need right-click -> Open (or xattr -cr) on first launch.
// Registered as both afterPack and afterSign: with identity:null the
// signing step is skipped, so afterPack guarantees this still runs
// before the dmg/zip are created. Running twice is harmless.
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');

exports.default = async function afterSign(context) {
  if (context.electronPlatformName !== 'darwin') return;

  const appName = context.packager.appInfo.productFilename;
  const appPath = path.join(context.appOutDir, `${appName}.app`);
  if (!fs.existsSync(appPath)) {
    throw new Error(`after-sign: app not found at ${appPath}`);
  }

  console.log(`after-sign: ad-hoc signing ${appPath}`);
  execFileSync('codesign', ['--force', '--deep', '--sign', '-', appPath], {
    stdio: 'inherit',
  });
};
