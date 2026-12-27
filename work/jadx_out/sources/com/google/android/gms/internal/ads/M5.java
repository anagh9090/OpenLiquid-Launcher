package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class M5 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RunnableC1022o f9281a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J5 f9282b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f9283c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f9284d;

    public /* synthetic */ M5(RunnableC1022o runnableC1022o, J5 j52, WebView webView, boolean z5) {
        this.f9281a = runnableC1022o;
        this.f9282b = j52;
        this.f9283c = webView;
        this.f9284d = z5;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        N5 n5 = (N5) this.f9281a.f13327n;
        J5 j52 = this.f9282b;
        WebView webView = this.f9283c;
        String str = (String) obj;
        boolean z5 = this.f9284d;
        n5.getClass();
        synchronized (j52.g) {
            j52.f8843m--;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("text");
                if (!n5.f9436x && !TextUtils.isEmpty(webView.getTitle())) {
                    j52.b(webView.getTitle() + "\n" + optString, z5, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    j52.b(optString, z5, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (j52.e()) {
                n5.f9426n.p(j52);
            }
        } catch (JSONException unused) {
            E1.k.d("Json string may be malformed.");
        } catch (Throwable th) {
            E1.k.j(3);
            A1.r.f67A.g.i("ContentFetchTask.processWebViewContent", th);
        }
    }
}
