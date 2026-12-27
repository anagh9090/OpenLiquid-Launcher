package com.google.android.gms.internal.ads;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* renamed from: com.google.android.gms.internal.ads.He, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0300He extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public final C0354Qe f8567a;

    public C0300He(C0354Qe c0354Qe) {
        this.f8567a = c0354Qe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context b(WebView webView) {
        if (!(webView instanceof InterfaceC0306Ie)) {
            return webView.getContext();
        }
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) webView;
        Activity d6 = interfaceC0306Ie.d();
        if (d6 != null) {
            return d6;
        }
        return interfaceC0306Ie.getContext();
    }

    public final boolean a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z5) {
        A1.a aVar;
        C0354Qe c0354Qe = this.f8567a;
        if (c0354Qe != null) {
            try {
                C0390We c0390We = c0354Qe.f9850k.f10198x;
                if (c0390We != null && (aVar = c0390We.f10810F) != null && aVar != null && !aVar.b()) {
                    aVar.a("window." + str + "('" + str3 + "')");
                    return false;
                }
            } catch (WindowManager.BadTokenException unused) {
                E1.k.j(5);
                return true;
            }
        }
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        AlertDialog.Builder i6 = com.google.android.gms.ads.internal.util.J.i(context);
        i6.setTitle(str2);
        if (z5) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            i6.setView(linearLayout).setPositiveButton(R.string.ok, new Sm(2, jsPromptResult, editText)).setNegativeButton(R.string.cancel, new DialogInterfaceOnClickListenerC1172rb(1, jsPromptResult)).setOnCancelListener(new DialogInterfaceOnCancelListenerC0279Ee(1, jsPromptResult)).create().show();
            return true;
        }
        i6.setMessage(str3).setPositiveButton(R.string.ok, new DialogInterfaceOnClickListenerC0286Fe(jsResult, 1)).setNegativeButton(R.string.cancel, new DialogInterfaceOnClickListenerC0286Fe(jsResult, 0)).setOnCancelListener(new DialogInterfaceOnCancelListenerC0279Ee(0, jsResult)).create().show();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof InterfaceC0306Ie)) {
            E1.k.h("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        D1.b Z5 = ((InterfaceC0306Ie) webView).Z();
        if (Z5 == null) {
            E1.k.h("Tried to close an AdWebView not associated with an overlay.");
        } else {
            Z5.b();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String message = consoleMessage.message();
        String sourceId = consoleMessage.sourceId();
        int lineNumber = consoleMessage.lineNumber();
        StringBuilder sb = new StringBuilder("JS: ");
        sb.append(message);
        sb.append(" (");
        sb.append(sourceId);
        sb.append(":");
        String p5 = Up.p(sb, lineNumber, ")");
        if (p5.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i6 = AbstractC0293Ge.f8336a[consoleMessage.messageLevel().ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3 && i6 != 4) {
                    if (i6 != 5) {
                        E1.k.g(p5);
                    } else {
                        E1.k.d(p5);
                    }
                } else {
                    E1.k.g(p5);
                }
            } else {
                E1.k.h(p5);
            }
        } else {
            E1.k.e(p5);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z5, boolean z6, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        C0390We c0390We = this.f8567a.f9850k.f10198x;
        if (c0390We != null) {
            webView2.setWebViewClient(c0390We);
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j6, long j7, long j8, WebStorage.QuotaUpdater quotaUpdater) {
        long j9 = 5242880 - j8;
        if (j9 <= 0) {
            quotaUpdater.updateQuota(j6);
            return;
        }
        if (j6 == 0) {
            if (j7 > j9 || j7 > 1048576) {
                j7 = 0;
            }
        } else if (j7 == 0) {
            j7 = Math.min(Math.min(131072L, j9) + j6, 1048576L);
        } else {
            if (j7 <= Math.min(1048576 - j6, j9)) {
                j6 += j7;
            }
            j7 = j6;
        }
        quotaUpdater.updateQuota(j7);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        boolean z5;
        if (callback != null) {
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            C0354Qe c0354Qe = this.f8567a;
            if (com.google.android.gms.ads.internal.util.J.a(c0354Qe.getContext(), "android.permission.ACCESS_FINE_LOCATION") || com.google.android.gms.ads.internal.util.J.a(c0354Qe.getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
                z5 = true;
            } else {
                z5 = false;
            }
            callback.invoke(str, z5, true);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        D1.b Z5 = this.f8567a.f9850k.Z();
        if (Z5 == null) {
            E1.k.h("Could not get ad overlay when hiding custom view.");
        } else {
            Z5.h();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return a(b(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return a(b(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i6, WebChromeClient.CustomViewCallback customViewCallback) {
        D1.b Z5 = this.f8567a.f9850k.Z();
        if (Z5 == null) {
            E1.k.h("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        Activity activity = Z5.f832l;
        FrameLayout frameLayout = new FrameLayout(activity);
        Z5.f838r = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        Z5.f838r.addView(view, -1, -1);
        activity.setContentView(Z5.f838r);
        Z5.f825B = true;
        Z5.f839s = customViewCallback;
        Z5.f837q = true;
        Z5.G3(i6);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
