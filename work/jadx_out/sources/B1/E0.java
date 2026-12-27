package B1;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.BinderC0241j;
import com.google.android.gms.ads.internal.util.RunnableC0242k;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.C1110q;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.F9;
import com.google.android.gms.internal.ads.Ol;
import com.google.android.gms.internal.ads.Pl;
import com.google.android.gms.internal.ads.Rv;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import z1.InterfaceC2266a;

/* loaded from: classes.dex */
public final class E0 {

    /* renamed from: h, reason: collision with root package name */
    public static E0 f308h;

    /* renamed from: a, reason: collision with root package name */
    public final Object f309a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f310b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f311c;

    /* renamed from: d, reason: collision with root package name */
    public Object f312d;
    public Serializable e;

    /* renamed from: f, reason: collision with root package name */
    public Object f313f;
    public Object g;

    public E0(int i6) {
        switch (i6) {
            case 1:
                this.f309a = new Object();
                this.f312d = "";
                this.e = "";
                this.f310b = false;
                this.f311c = false;
                this.f313f = "";
                return;
            default:
                this.f309a = new Object();
                this.f310b = false;
                this.f311c = false;
                this.f312d = new Object();
                this.g = new u1.l(new ArrayList());
                this.e = new ArrayList();
                return;
        }
    }

    public static E0 f() {
        E0 e02;
        synchronized (E0.class) {
            try {
                if (f308h == null) {
                    f308h = new E0(0);
                }
                e02 = f308h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e02;
    }

    public static void h(Context context, String str, boolean z5, boolean z6) {
        if (!(context instanceof Activity)) {
            E1.k.g("Can not create dialog without Activity Context");
        } else {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0242k(context, str, z5, z6));
        }
    }

    public static final String m(Context context, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", A1.r.f67A.f70c.w(context, str2));
        new com.google.android.gms.ads.internal.util.t(context);
        com.google.android.gms.ads.internal.util.r a6 = com.google.android.gms.ads.internal.util.t.a(0, str, hashMap, null);
        try {
            return (String) a6.f7474k.get(((Integer) r.f441d.f444c.a(AbstractC1293u7.f14629l4)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            "Interrupted while retrieving a response from: ".concat(String.valueOf(str));
            E1.k.f();
            a6.cancel(true);
            return null;
        } catch (TimeoutException unused2) {
            "Timeout while retrieving a response from: ".concat(String.valueOf(str));
            E1.k.f();
            a6.cancel(true);
            return null;
        } catch (Exception unused3) {
            "Error retrieving a response from: ".concat(String.valueOf(str));
            E1.k.f();
            return null;
        }
    }

    public static C1110q o(List list) {
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashMap.put(((F9) it.next()).f8153k, new C1110q(27));
        }
        return new C1110q(28);
    }

    public void a(Context context) {
        if (((InterfaceC0006a0) this.f313f) == null) {
            this.f313f = (InterfaceC0006a0) new C0025k(C0035p.f435f.f437b, context).d(context, false);
        }
    }

    public void b(Context context) {
        Pl pl;
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue() && (pl = (Pl) this.g) != null) {
            pl.d(new BinderC0241j(this, context), Ol.f9637n);
        }
    }

    public void c(Context context, String str, String str2) {
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        com.google.android.gms.ads.internal.util.J.q(context, n(context, (String) r.f441d.f444c.a(AbstractC1293u7.f14604h4), str, str2));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [z1.a, java.lang.Object] */
    public InterfaceC2266a d() {
        boolean z5;
        C1110q o5;
        synchronized (this.f312d) {
            try {
                InterfaceC0006a0 interfaceC0006a0 = (InterfaceC0006a0) this.f313f;
                if (interfaceC0006a0 != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    try {
                        o5 = o(interfaceC0006a0.h());
                    } catch (RemoteException unused) {
                        E1.k.e("Unable to get Initialization status.");
                        return new Object();
                    }
                } else {
                    throw new IllegalStateException("MobileAds.initialize() must be called prior to getting initialization status.");
                }
            } finally {
            }
        }
        return o5;
    }

    public void e(Context context, String str, String str2, String str3) {
        Uri.Builder buildUpon = n(context, (String) r.f441d.f444c.a(AbstractC1293u7.f14624k4), str3, str).buildUpon();
        buildUpon.appendQueryParameter("debugData", str2);
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        com.google.android.gms.ads.internal.util.J.j(context, str, buildUpon.build().toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        if (r4 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(boolean z5) {
        synchronized (this.f309a) {
            try {
                this.f311c = z5;
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
                    A1.r.f67A.g.d().b(z5);
                    Pl pl = (Pl) this.g;
                    if (pl != null) {
                        if (!pl.f9766u) {
                            if (z5) {
                                pl.i();
                                if (!pl.f9764s) {
                                    pl.n();
                                }
                            }
                            if (!pl.f()) {
                                pl.m();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean i(Context context, String str, String str2) {
        C1161r7 c1161r7 = AbstractC1293u7.f14617j4;
        r rVar = r.f441d;
        String m5 = m(context, n(context, (String) rVar.f444c.a(c1161r7), str, str2).toString(), str2);
        if (TextUtils.isEmpty(m5)) {
            E1.k.d("Not linked for debug signals.");
            return false;
        }
        try {
            boolean equals = "1".equals(new JSONObject(m5.trim()).optString("debug_mode"));
            g(equals);
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
                com.google.android.gms.ads.internal.util.H d6 = A1.r.f67A.g.d();
                if (true != equals) {
                    str = "";
                }
                d6.a(str);
            }
            return equals;
        } catch (JSONException unused) {
            E1.k.j(5);
            return false;
        }
    }

    public boolean j() {
        boolean z5;
        synchronized (this.f309a) {
            z5 = this.f311c;
        }
        return z5;
    }

    public boolean k() {
        boolean z5;
        synchronized (this.f309a) {
            z5 = this.f310b;
        }
        return z5;
    }

    public boolean l(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && k()) {
            E1.k.d("Sending troubleshooting signals to the server.");
            e(context, str, str2, str3);
            return true;
        }
        return false;
    }

    public Uri n(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f309a) {
            if (TextUtils.isEmpty((String) this.f312d)) {
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                try {
                    FileInputStream openFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    a2.b.d(openFileInput, byteArrayOutputStream, true);
                    str5 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (IOException unused) {
                    E1.k.d("Error reading from internal storage.");
                    str5 = "";
                }
                this.f312d = str5;
                if (TextUtils.isEmpty(str5)) {
                    com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                    String uuid = UUID.randomUUID().toString();
                    this.f312d = uuid;
                    try {
                        FileOutputStream openFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        openFileOutput.write(uuid.getBytes("UTF-8"));
                        openFileOutput.close();
                    } catch (Exception unused2) {
                        E1.k.f();
                    }
                }
            }
            str4 = (String) this.f312d;
        }
        buildUpon.appendQueryParameter("linkedDeviceId", str4);
        buildUpon.appendQueryParameter("adSlotPath", str2);
        buildUpon.appendQueryParameter("afmaVersion", str3);
        return buildUpon.build();
    }

    public void p(Context context) {
        try {
            if (C0922lo.f13022m == null) {
                C0922lo.f13022m = new C0922lo(10);
            }
            Object obj = null;
            if (((AtomicBoolean) C0922lo.f13022m.f13024l).compareAndSet(false, true)) {
                new Thread(new Rv(8, context, obj)).start();
            }
            ((InterfaceC0006a0) this.f313f).k();
            ((InterfaceC0006a0) this.f313f).D0(new d2.b(null), null);
        } catch (RemoteException unused) {
            E1.k.j(5);
        }
    }
}
