package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.x;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public Random f4825a = new Random();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f4826b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f4827c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4828d = new HashMap();
    public ArrayList e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final transient HashMap f4829f = new HashMap();
    public final HashMap g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final Bundle f4830h = new Bundle();

    public final boolean a(int i6, int i7, Intent intent) {
        String str = (String) this.f4826b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f4829f.get(str);
        if (dVar != null) {
            b bVar = dVar.f4821a;
            if (this.e.contains(str)) {
                bVar.m(dVar.f4822b.H(i7, intent));
                this.e.remove(str);
                return true;
            }
        }
        this.g.remove(str);
        this.f4830h.putParcelable(str, new a(i7, intent));
        return true;
    }

    public abstract void b(int i6, e2.e eVar, Intent intent);

    public final c c(final String str, ComponentActivity componentActivity, final x xVar, final b bVar) {
        t tVar = componentActivity.f4779n;
        if (tVar.f6293c.compareTo(EnumC0210m.f6285n) < 0) {
            e(str);
            HashMap hashMap = this.f4828d;
            e eVar = (e) hashMap.get(str);
            if (eVar == null) {
                eVar = new e(tVar);
            }
            p pVar = new p() { // from class: androidx.activity.result.ActivityResultRegistry$1
                @Override // androidx.lifecycle.p
                public final void a(r rVar, EnumC0209l enumC0209l) {
                    boolean equals = EnumC0209l.ON_START.equals(enumC0209l);
                    String str2 = str;
                    f fVar = f.this;
                    if (equals) {
                        HashMap hashMap2 = fVar.f4829f;
                        b bVar2 = bVar;
                        hashMap2.put(str2, new d(bVar2, xVar));
                        HashMap hashMap3 = fVar.g;
                        if (hashMap3.containsKey(str2)) {
                            Object obj = hashMap3.get(str2);
                            hashMap3.remove(str2);
                            bVar2.m(obj);
                        }
                        Bundle bundle = fVar.f4830h;
                        a aVar = (a) bundle.getParcelable(str2);
                        if (aVar != null) {
                            bundle.remove(str2);
                            bVar2.m(new a(aVar.f4815k, aVar.f4816l));
                            return;
                        }
                        return;
                    }
                    if (EnumC0209l.ON_STOP.equals(enumC0209l)) {
                        fVar.f4829f.remove(str2);
                    } else if (EnumC0209l.ON_DESTROY.equals(enumC0209l)) {
                        fVar.f(str2);
                    }
                }
            };
            eVar.f4823a.a(pVar);
            eVar.f4824b.add(pVar);
            hashMap.put(str, eVar);
            return new c(this, str, xVar, 0);
        }
        throw new IllegalStateException("LifecycleOwner " + componentActivity + " is attempting to register while current state is " + tVar.f6293c + ". LifecycleOwners must call register before they are STARTED.");
    }

    public final c d(String str, e2.e eVar, b bVar) {
        e(str);
        this.f4829f.put(str, new d(bVar, eVar));
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            bVar.m(obj);
        }
        Bundle bundle = this.f4830h;
        a aVar = (a) bundle.getParcelable(str);
        if (aVar != null) {
            bundle.remove(str);
            bVar.m(eVar.H(aVar.f4815k, aVar.f4816l));
        }
        return new c(this, str, eVar, 1);
    }

    public final void e(String str) {
        HashMap hashMap = this.f4827c;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        int nextInt = this.f4825a.nextInt(2147418112);
        while (true) {
            int i6 = nextInt + 65536;
            HashMap hashMap2 = this.f4826b;
            if (hashMap2.containsKey(Integer.valueOf(i6))) {
                nextInt = this.f4825a.nextInt(2147418112);
            } else {
                hashMap2.put(Integer.valueOf(i6), str);
                hashMap.put(str, Integer.valueOf(i6));
                return;
            }
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.e.contains(str) && (num = (Integer) this.f4827c.remove(str)) != null) {
            this.f4826b.remove(num);
        }
        this.f4829f.remove(str);
        HashMap hashMap = this.g;
        if (hashMap.containsKey(str)) {
            Objects.toString(hashMap.get(str));
            hashMap.remove(str);
        }
        Bundle bundle = this.f4830h;
        if (bundle.containsKey(str)) {
            Objects.toString(bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap hashMap2 = this.f4828d;
        e eVar = (e) hashMap2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.f4824b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                eVar.f4823a.f((p) obj);
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
