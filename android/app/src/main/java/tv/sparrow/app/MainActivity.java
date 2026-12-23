package tv.sparrow.app;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int PICK_FILE = 1;
    private WebView web;
    private ValueCallback<Uri[]> filePick;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        web.setWebChromeClient(new WebChromeClient() {
            // Without this the WebView ignores <input type="file">.
            @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> callback, FileChooserParams params) {
                if (filePick != null) filePick.onReceiveValue(null);
                filePick = callback;
                // M3U/XMLTV have no reliable MIME type, so only image inputs are filtered.
                String[] accept = params.getAcceptTypes();
                boolean image = accept.length > 0 && accept[0].startsWith("image/");
                Intent pick = new Intent(Intent.ACTION_GET_CONTENT);
                pick.addCategory(Intent.CATEGORY_OPENABLE);
                pick.setType(image ? "image/*" : "*/*");
                try {
                    startActivityForResult(pick, PICK_FILE);
                } catch (ActivityNotFoundException e) {
                    filePick = null;
                    callback.onReceiveValue(null);
                    Toast.makeText(MainActivity.this, "אין במכשיר אפליקציה לבחירת קבצים", Toast.LENGTH_LONG).show();
                }
                return true;
            }
        });
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
                String url = req.getUrl().toString();
                // App shell stays inside; external services open in their official app/browser.
                if (url.startsWith("file:///android_asset/")) return false;
                // The page's "exit" button, after the user confirmed.
                if (url.equals("sparrow://exit")) { if (req.isForMainFrame()) finish(); return true; }
                try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception ignored) {}
                return true;
            }
        });
        web.setFocusable(true); web.setFocusableInTouchMode(true);
        setContentView(web); web.requestFocus();
        if (savedInstanceState == null) web.loadUrl("file:///android_asset/index.html");
        else web.restoreState(savedInstanceState);
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request != PICK_FILE || filePick == null) return;
        filePick.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result, data));
        filePick = null;
    }

    @Override protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); web.saveState(out); }
    // Back and the TV keys the WebView does not reliably pass to the page.
    @Override public boolean dispatchKeyEvent(KeyEvent e) {
        final boolean down = e.getAction() == KeyEvent.ACTION_DOWN;
        if (e.getKeyCode() == KeyEvent.KEYCODE_BACK) {
            if (!down && !e.isCanceled()) {
                // The page decides; if it cannot answer, Back still closes the app.
                web.evaluateJavascript("!!(window.sparrowBack&&window.sparrowBack())",
                        handled -> { if (!"true".equals(handled)) finish(); });
            }
            return true;
        }
        String key = pageKey(e.getKeyCode());
        if (key == null) return super.dispatchKeyEvent(e);
        if (down && e.getRepeatCount() == 0) {
            web.evaluateJavascript("document.activeElement.dispatchEvent(new KeyboardEvent('keydown',{key:'"
                    + key + "',bubbles:true,cancelable:true}))", null);
        }
        return true;
    }

    private static String pageKey(int code) {
        switch (code) {
            case KeyEvent.KEYCODE_CHANNEL_UP: return "ChannelUp";
            case KeyEvent.KEYCODE_CHANNEL_DOWN: return "ChannelDown";
            case KeyEvent.KEYCODE_GUIDE: return "Guide";
            case KeyEvent.KEYCODE_LAST_CHANNEL: return "LastChannel";
            case KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE: return "MediaPlayPause";
            case KeyEvent.KEYCODE_MEDIA_PLAY: return "MediaPlay";
            case KeyEvent.KEYCODE_MEDIA_PAUSE: return "MediaPause";
            case KeyEvent.KEYCODE_MEDIA_STOP: return "MediaStop";
            default: return null;
        }
    }

    @Override protected void onDestroy() { if (web != null) web.destroy(); super.onDestroy(); }
}
