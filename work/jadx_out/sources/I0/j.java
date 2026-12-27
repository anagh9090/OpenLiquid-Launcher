package I0;

import B1.r;
import G3.s;
import android.animation.Animator;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.B;
import androidx.fragment.app.M;
import androidx.fragment.app.y;
import c3.AbstractC0230c;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C0971mt;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Ds;
import com.google.android.gms.internal.ads.Pr;
import com.google.android.gms.internal.ads.T7;
import com.google.android.material.navigation.NavigationView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.MainActivity;
import h4.InterfaceC1795b;
import i3.C1828b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import l.InterfaceC1882i;
import l.MenuC1884k;
import m.W;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2148d;

/* loaded from: classes.dex */
public final class j implements WebMessageListenerBoundaryInterface, Ds, B2.i, s, InterfaceC1882i, Z2.n, W, K.b, androidx.activity.result.b, f4.b, I3.b {

    /* renamed from: m, reason: collision with root package name */
    public static j f1534m;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1535k;

    /* renamed from: l, reason: collision with root package name */
    public Object f1536l;

    public /* synthetic */ j(int i6, Object obj) {
        this.f1535k = i6;
        this.f1536l = obj;
    }

    public static void h(Context context, C2148d c2148d, M1.a aVar) {
        AbstractC1293u7.a(context);
        if (((Boolean) T7.f10286j.t()).booleanValue()) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new B3.g(context, c2148d, aVar, 8, false));
                return;
            }
        }
        new C0339Ob(0, context, c2148d.f24264a).m(aVar);
    }

    public static j i(int i6, int i7, int i8) {
        return new j(12, AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, false, i8));
    }

    @Override // f4.b
    public void a(Object obj) {
        boolean z5;
        ((com.luutinhit.launcher6.appslibrary.n) this.f1536l).f17739p.clear();
        ((com.luutinhit.launcher6.appslibrary.n) this.f1536l).f17739p.addAll((ArrayList) obj);
        com.luutinhit.launcher6.appslibrary.n nVar = (com.luutinhit.launcher6.appslibrary.n) this.f1536l;
        C1828b c1828b = nVar.f17737n;
        ArrayList arrayList = nVar.f17739p;
        c1828b.getClass();
        c1828b.f21843n = new ArrayList(arrayList);
        c1828b.f();
        ((com.luutinhit.launcher6.appslibrary.n) this.f1536l).L();
        com.luutinhit.launcher6.appslibrary.n nVar2 = (com.luutinhit.launcher6.appslibrary.n) this.f1536l;
        com.luutinhit.launcher6.appslibrary.e eVar = nVar2.f17728K;
        if (eVar != null) {
            ArrayList arrayList2 = nVar2.f17739p;
            Launcher launcher = nVar2.f17734k;
            if (launcher != null && launcher.isDarkMode) {
                z5 = true;
            } else {
                z5 = false;
            }
            eVar.i(arrayList2, z5, Launcher.isUseLiquidGlass);
        }
    }

    @Override // l.InterfaceC1882i
    public boolean b(MenuC1884k menuC1884k, MenuItem menuItem) {
        K2.b bVar = ((NavigationView) this.f1536l).f16284r;
        if (bVar != null) {
            MainActivity mainActivity = (MainActivity) bVar;
            int itemId = menuItem.getItemId();
            if (itemId == R.id.nav_how_to_use) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("vnd.youtube:DGTF7PZoVTg"));
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=DGTF7PZoVTg"));
                    try {
                        mainActivity.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                        mainActivity.startActivity(intent2);
                    }
                    return true;
                } catch (Throwable unused2) {
                    Toast.makeText(mainActivity.f19650L, R.string.application_not_found, 0).show();
                    return true;
                }
            }
            if (itemId == R.id.nav_menu_policy) {
                mainActivity.O("https://luutinhit.blogspot.com/2018/09/launcher-ios-12-policy.html");
                return true;
            }
            if (itemId == R.id.nav_menu_web) {
                mainActivity.O("https://luutinhit.blogspot.com");
                return true;
            }
            if (itemId == R.id.nav_menu_about) {
                mainActivity.O("https://luutinhit.blogspot.com/2018/11/launcher-ios.html");
                return true;
            }
            if (itemId == R.id.nav_reload_launcher) {
                try {
                    com.bumptech.glide.d.T(mainActivity, R.string.reload_launcher, R.string.reload_launcher_message, android.R.string.cancel, android.R.string.ok, false, new com.luutinhit.launcherios.e(mainActivity, 1), null);
                    return true;
                } catch (Throwable unused3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        ((com.luutinhit.launcher6.appslibrary.n) this.f1536l).f17723F = (AtomicReference) interfaceC1795b;
    }

    @Override // com.google.android.gms.internal.ads.Ds
    public void e(int i6, long j6) {
        ((A1.h) this.f1536l).f26r.h(i6, System.currentTimeMillis() - j6);
    }

    @Override // K.b
    public void f() {
        switch (this.f1535k) {
            case C0898l7.zzm /* 21 */:
                ((Animator) this.f1536l).end();
                return;
            default:
                ((M) this.f1536l).a();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ds
    public void g(int i6, long j6, String str) {
        ((A1.h) this.f1536l).f26r.k(i6, System.currentTimeMillis() - j6, null, null, str);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public void j(int i6, boolean z5, boolean z6) {
        MainActivity mainActivity;
        AppCompatImageView appCompatImageView;
        if (((z5 && !z6) || (!z5 && z6)) && (appCompatImageView = (mainActivity = (MainActivity) this.f1536l).f19653O) != null && appCompatImageView.getMeasuredHeight() > 0) {
            float measuredHeight = (i6 / mainActivity.f19653O.getMeasuredHeight()) + 1.0f;
            f3.F(mainActivity.f19653O, measuredHeight);
            f3.G(mainActivity.f19653O, measuredHeight);
        }
    }

    public void k() {
        synchronized (this.f1536l) {
        }
    }

    public void l(C0971mt c0971mt) {
        D1.m mVar = (D1.m) this.f1536l;
        mVar.getClass();
        String str = c0971mt.f13174b;
        if (!TextUtils.isEmpty(str)) {
            if (!((Boolean) r.f441d.f444c.a(AbstractC1293u7.za)).booleanValue()) {
                mVar.f874m = str;
            }
        }
        int i6 = c0971mt.f13173a;
        switch (i6) {
            case 8152:
                mVar.k("onLMDOverlayOpened", new HashMap());
                return;
            case 8153:
                mVar.k("onLMDOverlayClicked", new HashMap());
                return;
            case 8154:
            case 8156:
            case 8158:
            case 8159:
            default:
                return;
            case 8155:
                mVar.k("onLMDOverlayClose", new HashMap());
                return;
            case 8157:
                mVar.f874m = null;
                mVar.f875n = null;
                mVar.f873l = false;
                return;
            case 8160:
            case 8161:
            case 8162:
                HashMap hashMap = new HashMap();
                hashMap.put("error", String.valueOf(i6));
                mVar.k("onLMDOverlayFailedToOpen", hashMap);
                return;
        }
    }

    @Override // androidx.activity.result.b
    public void m(Object obj) {
        androidx.activity.result.a aVar = (androidx.activity.result.a) obj;
        B b2 = (B) this.f1536l;
        y yVar = (y) b2.f6028w.pollFirst();
        if (yVar != null) {
            androidx.fragment.app.o q5 = b2.f6010c.q(yVar.f6234k);
            if (q5 == null) {
                return;
            }
            q5.r(yVar.f6235l, aVar.f4815k, aVar.f4816l);
        }
    }

    @Override // f4.b
    public void onError(Throwable th) {
        Toast.makeText(((com.luutinhit.launcher6.appslibrary.n) this.f1536l).f17734k, R.string.action_move_to_workspace, 1).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9 A[ORIG_RETURN, RETURN] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z5, InvocationHandler invocationHandler2) {
        H0.b bVar;
        H0.b bVar2;
        String str;
        Pr pr;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) e5.b.e(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        j[] jVarArr = new j[ports.length];
        for (int i6 = 0; i6 < ports.length; i6++) {
            InvocationHandler invocationHandler3 = ports[i6];
            j jVar = new j(6, false);
            jVar.f1536l = (WebMessagePortBoundaryInterface) e5.b.e(WebMessagePortBoundaryInterface.class, invocationHandler3);
            jVarArr[i6] = jVar;
        }
        if (m.f1538a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) e5.b.e(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    bVar2 = null;
                    if (bVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) e5.b.e(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        Cl cl = (Cl) this.f1536l;
                        int i7 = bVar2.f1433b;
                        if (i7 == 0) {
                            try {
                                JSONObject jSONObject = new JSONObject(bVar2.f1432a);
                                String string = jSONObject.getString("method");
                                String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
                                boolean equals = string.equals("startSession");
                                C0431ad c0431ad = (C0431ad) cl.f7545l;
                                if (!equals) {
                                    if (string.equals("finishSession") && (pr = (Pr) ((HashMap) c0431ad.f11334n).get(string2)) != null) {
                                        pr.a();
                                        ((HashMap) c0431ad.f11334n).remove(string2);
                                        return;
                                    }
                                    return;
                                }
                                C0431ad.g(c0431ad, string2);
                                return;
                            } catch (JSONException unused) {
                                return;
                            }
                        }
                        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
                        if (i7 == 0) {
                            str = "String";
                        } else if (i7 != 1) {
                            str = "Unknown";
                        } else {
                            str = "ArrayBuffer";
                        }
                        sb.append(str);
                        sb.append(" expected, but got ");
                        sb.append("String");
                        throw new IllegalStateException(sb.toString());
                    }
                    return;
                }
                bVar = new H0.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            } else {
                bVar = new H0.b(webMessagePayloadBoundaryInterface.getAsString());
            }
        } else {
            bVar = new H0.b(webMessageBoundaryInterface.getData());
        }
        bVar2 = bVar;
        if (bVar2 == null) {
        }
    }

    @Override // Z2.n
    public Object v() {
        Constructor constructor = (Constructor) this.f1536l;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0230c.b(constructor) + "' with no args", e4);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0230c.b(constructor) + "' with no args", e6.getCause());
        }
    }

    public /* synthetic */ j(int i6, boolean z5) {
        this.f1535k = i6;
    }

    public j(J0.f fVar) {
        this.f1535k = 25;
        this.f1536l = Collections.unmodifiableMap(new HashMap(fVar.f1761a));
    }

    public j(int i6) {
        this.f1535k = i6;
        switch (i6) {
            case 26:
                this.f1536l = new ConcurrentHashMap();
                new AtomicInteger(0);
                return;
            default:
                this.f1536l = new Object();
                new Handler(Looper.getMainLooper(), new K3.b(1, this));
                return;
        }
    }

    public j(TextView textView) {
        this.f1535k = 17;
        this.f1536l = new Z.g(textView);
    }

    @Override // f4.b
    public void d() {
    }

    @Override // l.InterfaceC1882i
    public void u(MenuC1884k menuC1884k) {
    }
}
