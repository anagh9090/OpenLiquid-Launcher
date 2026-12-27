package A1;

import B1.C0035p;
import B1.InterfaceC0050x;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.C0795is;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.M4;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class l extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45b;

    public /* synthetic */ l(int i6, Object obj) {
        this.f44a = i6;
        this.f45b = obj;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.f44a) {
            case 0:
                q qVar = (q) this.f45b;
                InterfaceC0050x interfaceC0050x = qVar.f64q;
                if (interfaceC0050x != null) {
                    try {
                        interfaceC0050x.q(K.G(1, null, null));
                    } catch (RemoteException e) {
                        E1.k.i("#007 Could not call remote method.", e);
                    }
                }
                InterfaceC0050x interfaceC0050x2 = qVar.f64q;
                if (interfaceC0050x2 != null) {
                    try {
                        interfaceC0050x2.D(0);
                        return;
                    } catch (RemoteException e4) {
                        E1.k.i("#007 Could not call remote method.", e4);
                        return;
                    }
                }
                return;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f44a) {
            case 1:
                renderProcessGoneDetail.toString();
                String.valueOf(webView);
                C0795is c0795is = (C0795is) this.f45b;
                if (c0795is.a() == webView) {
                    c0795is.f12188b = new WeakReference(null);
                }
                webView.destroy();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.f44a) {
            case 0:
                q qVar = (q) this.f45b;
                int i6 = 0;
                if (str.startsWith(qVar.u())) {
                    return false;
                }
                if (str.startsWith("gmsg://noAdLoaded")) {
                    InterfaceC0050x interfaceC0050x = qVar.f64q;
                    if (interfaceC0050x != null) {
                        try {
                            interfaceC0050x.q(K.G(3, null, null));
                        } catch (RemoteException e) {
                            E1.k.i("#007 Could not call remote method.", e);
                        }
                    }
                    InterfaceC0050x interfaceC0050x2 = qVar.f64q;
                    if (interfaceC0050x2 != null) {
                        try {
                            interfaceC0050x2.D(3);
                        } catch (RemoteException e4) {
                            E1.k.i("#007 Could not call remote method.", e4);
                        }
                    }
                    qVar.G3(0);
                } else if (str.startsWith("gmsg://scriptLoadFailed")) {
                    InterfaceC0050x interfaceC0050x3 = qVar.f64q;
                    if (interfaceC0050x3 != null) {
                        try {
                            interfaceC0050x3.q(K.G(1, null, null));
                        } catch (RemoteException e6) {
                            E1.k.i("#007 Could not call remote method.", e6);
                        }
                    }
                    InterfaceC0050x interfaceC0050x4 = qVar.f64q;
                    if (interfaceC0050x4 != null) {
                        try {
                            interfaceC0050x4.D(0);
                        } catch (RemoteException e7) {
                            E1.k.i("#007 Could not call remote method.", e7);
                        }
                    }
                    qVar.G3(0);
                } else {
                    boolean startsWith = str.startsWith("gmsg://adResized");
                    Context context = qVar.f61n;
                    if (startsWith) {
                        InterfaceC0050x interfaceC0050x5 = qVar.f64q;
                        if (interfaceC0050x5 != null) {
                            try {
                                interfaceC0050x5.d();
                            } catch (RemoteException e8) {
                                E1.k.i("#007 Could not call remote method.", e8);
                            }
                        }
                        String queryParameter = Uri.parse(str).getQueryParameter("height");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            try {
                                E1.f fVar = C0035p.f435f.f436a;
                                i6 = E1.f.n(context, Integer.parseInt(queryParameter));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        qVar.G3(i6);
                    } else if (!str.startsWith("gmsg://")) {
                        InterfaceC0050x interfaceC0050x6 = qVar.f64q;
                        if (interfaceC0050x6 != null) {
                            try {
                                interfaceC0050x6.r();
                                qVar.f64q.g();
                            } catch (RemoteException e9) {
                                E1.k.i("#007 Could not call remote method.", e9);
                            }
                        }
                        if (qVar.f65r != null) {
                            Uri parse = Uri.parse(str);
                            try {
                                parse = qVar.f65r.a(parse, context, null, null);
                            } catch (M4 unused2) {
                                E1.k.j(5);
                            }
                            str = parse.toString();
                        }
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        context.startActivity(intent);
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }
}
