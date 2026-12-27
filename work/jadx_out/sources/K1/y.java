package K1;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0788il;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final int f1995a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1996b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1997c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1998d;
    public final Map e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f1999f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    /* renamed from: h, reason: collision with root package name */
    public final C1007nl f2000h;

    /* renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f2001i;

    public y(C1007nl c1007nl) {
        this.f2000h = c1007nl;
        C1161r7 c1161r7 = AbstractC1293u7.m6;
        B1.r rVar = B1.r.f441d;
        this.f1995a = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        C1161r7 c1161r72 = AbstractC1293u7.n6;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        this.f1996b = ((Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).longValue();
        this.f1997c = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.r6)).booleanValue();
        this.f1998d = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.q6)).booleanValue();
        this.e = Collections.synchronizedMap(new w(this));
    }

    public final synchronized String a(String str, C0788il c0788il) {
        try {
            x xVar = (x) this.e.get(str);
            c0788il.f12534a.put("request_id", str);
            if (xVar != null) {
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.L6)).booleanValue()) {
                    this.e.remove(str);
                }
                String str2 = xVar.f1993b;
                c0788il.f12534a.put("mhit", "true");
                return str2;
            }
            c0788il.f12534a.put("mhit", "false");
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(String str) {
        this.e.remove(str);
    }

    public final synchronized boolean c(int i6, String str, String str2) {
        x xVar = (x) this.e.get(str);
        if (xVar == null) {
            return false;
        }
        xVar.f1994c.add(str2);
        if (xVar.f1994c.size() >= i6) {
            return false;
        }
        return true;
    }

    public final synchronized boolean d(String str, String str2) {
        x xVar = (x) this.e.get(str);
        if (xVar != null) {
            if (xVar.f1994c.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void e(C0788il c0788il) {
        try {
            try {
                if (!this.f1997c) {
                    return;
                }
                ArrayDeque arrayDeque = this.g;
                ArrayDeque clone = arrayDeque.clone();
                arrayDeque.clear();
                ArrayDeque arrayDeque2 = this.f1999f;
                ArrayDeque clone2 = arrayDeque2.clone();
                arrayDeque2.clear();
                AbstractC0257Bd.f7309a.execute(new F1.c(this, c0788il, clone, clone2, 1));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void f(C0788il c0788il, ArrayDeque arrayDeque, String str) {
        Pair pair;
        while (!arrayDeque.isEmpty()) {
            Pair pair2 = (Pair) arrayDeque.poll();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(c0788il.f12534a);
            this.f2001i = concurrentHashMap;
            concurrentHashMap.put("action", "ev");
            this.f2001i.put("e_r", str);
            this.f2001i.put("e_id", (String) pair2.first);
            if (this.f1998d) {
                try {
                    JSONObject jSONObject = new JSONObject((String) pair2.second);
                    pair = new Pair(com.bumptech.glide.d.m0(jSONObject.getJSONObject("extras").getString("query_info_type")), jSONObject.getString("request_agent"));
                } catch (JSONException unused) {
                    pair = new Pair("", "");
                }
                ConcurrentHashMap concurrentHashMap2 = this.f2001i;
                String str2 = (String) pair.first;
                if (!TextUtils.isEmpty(str2)) {
                    concurrentHashMap2.put("e_type", str2);
                }
                ConcurrentHashMap concurrentHashMap3 = this.f2001i;
                String str3 = (String) pair.second;
                if (!TextUtils.isEmpty(str3)) {
                    concurrentHashMap3.put("e_agent", str3);
                }
            }
            this.f2000h.a(this.f2001i, false);
        }
    }

    public final synchronized void g() {
        A1.r.f67A.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Iterator it = this.e.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (currentTimeMillis - ((x) entry.getValue()).f1992a.longValue() <= this.f1996b) {
                    break;
                }
                this.g.add(new Pair((String) entry.getKey(), ((x) entry.getValue()).f1993b));
                it.remove();
            }
        } catch (ConcurrentModificationException e) {
            A1.r.f67A.g.i("QueryJsonMap.removeExpiredEntries", e);
        }
    }
}
