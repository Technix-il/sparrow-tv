# Sparrow TV for Samsung Tizen

Samsung TVs only install signed packages, so CI ships this project as a zip
(`SparrowTV-tizen-project.zip`) and signing happens on your PC:

1. Install Tizen Studio with the TV extension.
2. Create a Samsung certificate (Tools → Certificate Manager; needs a Samsung account).
3. `bash ../scripts/prepare-platforms.sh`
4. Import this `tizen/` folder, build the signed `.wgt`:
   `tizen package -t wgt -s <your-profile> -- .`
5. TV: enable Developer Mode (Apps → 12345 → Developer mode ON, enter PC IP), then
   `tizen install -n SparrowTV.wgt -t <tv-target>`
