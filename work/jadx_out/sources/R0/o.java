package R0;

import P4.C0104l;
import android.content.Context;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import com.google.android.gms.internal.ads.AbstractC1088pe;
import com.google.android.gms.internal.ads.C0512cE;
import com.google.android.gms.internal.ads.C0585e0;
import com.google.android.gms.internal.ads.C1103pt;
import com.google.android.gms.internal.ads.C1300uE;
import com.google.android.gms.internal.ads.Dl;
import com.google.android.gms.internal.ads.El;
import com.google.android.gms.internal.ads.Kq;
import com.google.android.gms.internal.ads.Rq;
import com.google.android.gms.internal.ads.Ym;
import com.luutinhit.launcher6.InterfaceC1597l2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2892k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2893l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2894m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f2895n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f2896o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f2897p;

    public /* synthetic */ o(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, int i6) {
        this.f2892k = i6;
        this.f2897p = obj;
        this.f2893l = obj2;
        this.f2894m = serializable;
        this.f2895n = obj3;
        this.f2896o = obj4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        char c6;
        String str;
        switch (this.f2892k) {
            case 0:
                try {
                    if (!(((S0.k) this.f2893l).f3040k instanceof S0.a)) {
                        String uuid = ((UUID) this.f2894m).toString();
                        int e = ((p) this.f2897p).f2900c.e(uuid);
                        if (e != 0 && !AbstractC1854a.d(e)) {
                            ((p) this.f2897p).f2899b.g(uuid, (J0.h) this.f2895n);
                            ((Context) this.f2896o).startService(P0.a.b((Context) this.f2896o, uuid, (J0.h) this.f2895n));
                        } else {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                    }
                    ((S0.k) this.f2893l).j(null);
                    return;
                } catch (Throwable th) {
                    ((S0.k) this.f2893l).k(th);
                    return;
                }
            case 1:
                IBinder binder = ((Messenger) ((I0.j) this.f2893l).f1536l).getBinder();
                f5.h hVar = (f5.h) this.f2897p;
                androidx.media.a aVar = (androidx.media.a) ((MediaBrowserServiceCompat) hVar.f21401l).f6321l.get(binder);
                if (aVar != null) {
                    MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) hVar.f21401l;
                    HashMap hashMap = aVar.f6326c;
                    String str2 = (String) this.f2894m;
                    List list = (List) hashMap.get(str2);
                    if (list == null) {
                        list = new ArrayList();
                    }
                    Iterator it = list.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        IBinder iBinder = (IBinder) this.f2895n;
                        Bundle bundle = (Bundle) this.f2896o;
                        if (hasNext) {
                            N.a aVar2 = (N.a) it.next();
                            if (iBinder == aVar2.f2164a) {
                                Bundle bundle2 = (Bundle) aVar2.f2165b;
                                if (bundle != bundle2) {
                                    if (bundle == null) {
                                        if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                            return;
                                        }
                                    } else if (bundle2 == null) {
                                        if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                                            return;
                                        }
                                    } else if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            list.add(new N.a(iBinder, bundle));
                            hashMap.put(str2, list);
                            if (bundle == null) {
                                mediaBrowserServiceCompat.b();
                            } else {
                                mediaBrowserServiceCompat.b();
                            }
                            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + aVar.f6324a + " id=" + str2);
                        }
                    }
                } else {
                    return;
                }
                break;
            case 2:
                HashMap hashMap2 = new HashMap();
                hashMap2.put("event", "precacheCanceled");
                hashMap2.put("src", (String) this.f2893l);
                String str3 = (String) this.f2894m;
                if (!TextUtils.isEmpty(str3)) {
                    hashMap2.put("cachedSrc", str3);
                }
                String str4 = (String) this.f2895n;
                switch (str4.hashCode()) {
                    case -1947652542:
                        if (str4.equals("interrupted")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1396664534:
                        if (str4.equals("badUrl")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1347010958:
                        if (str4.equals("inProgress")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -918817863:
                        if (str4.equals("downloadTimeout")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -659376217:
                        if (str4.equals("contentLengthMissing")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -642208130:
                        if (str4.equals("playerFailed")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -354048396:
                        if (str4.equals("sizeExceeded")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -32082395:
                        if (str4.equals("externalAbort")) {
                            c6 = '\n';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3387234:
                        if (str4.equals("noop")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 96784904:
                        if (str4.equals("error")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 580119100:
                        if (str4.equals("expireFailed")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 725497484:
                        if (str4.equals("noCacheDir")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                switch (c6) {
                    case 6:
                    case 7:
                        str = "io";
                        break;
                    case '\b':
                    case '\t':
                        str = "network";
                        break;
                    case '\n':
                    case 11:
                        str = "policy";
                        break;
                    default:
                        str = "internal";
                        break;
                }
                hashMap2.put("type", str);
                hashMap2.put("reason", str4);
                String str5 = (String) this.f2896o;
                if (!TextUtils.isEmpty(str5)) {
                    hashMap2.put("message", str5);
                }
                AbstractC1088pe.h((AbstractC1088pe) this.f2897p, hashMap2);
                return;
            case 3:
                String str6 = (String) this.f2894m;
                Dl dl = (Dl) this.f2895n;
                Rq rq = (Rq) this.f2896o;
                ArrayList arrayList = (ArrayList) this.f2897p;
                El el = (El) this.f2893l;
                el.getClass();
                try {
                    try {
                        if (Objects.equals(str6, "com.google.ads.mediation.admob.AdMobAdapter")) {
                            dl.c();
                            return;
                        }
                        Context context = (Context) el.g.get();
                        if (context == null) {
                            context = el.f7912f;
                        }
                        try {
                            rq.f10023a.s3(new d2.b(context), dl, arrayList);
                            return;
                        } catch (Throwable th2) {
                            throw new Exception(th2);
                        }
                    } catch (RemoteException unused) {
                        E1.k.f();
                        return;
                    }
                } catch (RemoteException e4) {
                    throw new C0104l(4, e4);
                } catch (Kq unused2) {
                    dl.G3("Failed to initialize adapter. " + str6 + " does not implement the initialize() method.");
                    return;
                }
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.f2893l;
                C1103pt c1103pt = (C1103pt) this.f2894m;
                Handler handler = (Handler) this.f2895n;
                C0512cE c0512cE = (C0512cE) this.f2896o;
                C0585e0 c0585e0 = (C0585e0) this.f2897p;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (c1103pt != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new Ym(16, c1103pt, c0512cE));
                    }
                    c0585e0.c();
                    synchronized (C1300uE.f14723a0) {
                        try {
                            int i6 = C1300uE.f14725c0 - 1;
                            C1300uE.f14725c0 = i6;
                            if (i6 == 0) {
                                C1300uE.f14724b0.shutdown();
                                C1300uE.f14724b0 = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    if (c1103pt != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new Ym(16, c1103pt, c0512cE));
                    }
                    c0585e0.c();
                    synchronized (C1300uE.f14723a0) {
                        try {
                            int i7 = C1300uE.f14725c0 - 1;
                            C1300uE.f14725c0 = i7;
                            if (i7 == 0) {
                                C1300uE.f14724b0.shutdown();
                                C1300uE.f14724b0 = null;
                            }
                            throw th3;
                        } finally {
                        }
                    }
                }
            case 5:
                ((Launcher) this.f2897p).bindAppsAdded((ArrayList) this.f2893l, (ArrayList) this.f2894m, (ArrayList) this.f2895n, (ArrayList) this.f2896o);
                return;
            default:
                InterfaceC1597l2 m5 = ((LauncherModel) this.f2897p).m();
                if (m5 != null && ((InterfaceC1597l2) this.f2893l) == m5) {
                    m5.bindShortcutsHidden((ArrayList) this.f2894m, (ArrayList) this.f2895n, (com.luutinhit.launcher6.compat.q) this.f2896o);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f2892k = i6;
        this.f2893l = obj;
        this.f2894m = obj2;
        this.f2895n = obj3;
        this.f2896o = obj4;
        this.f2897p = obj5;
    }
}
