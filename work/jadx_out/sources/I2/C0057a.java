package I2;

import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.Cs;
import com.google.android.gms.internal.ads.Fs;
import com.google.android.gms.internal.ads.Gs;
import com.google.android.gms.internal.ads.Js;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: I2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0057a implements InterfaceC0137b, InterfaceC0138c {

    /* renamed from: k, reason: collision with root package name */
    public boolean f1557k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1558l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f1559m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f1560n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1561o;

    public C0057a(Context context, Looper looper, Cs cs) {
        this.f1561o = new Object();
        this.f1557k = false;
        this.f1558l = false;
        this.f1560n = cs;
        this.f1559m = new Gs(12800000, this, this, context, looper);
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        synchronized (this.f1561o) {
            try {
                if (this.f1558l) {
                    return;
                }
                this.f1558l = true;
                try {
                    Js js = (Js) ((Gs) this.f1559m).u();
                    Fs fs = new Fs(1, ((Cs) this.f1560n).d());
                    Parcel Q5 = js.Q();
                    AbstractC1467y5.c(Q5, fs);
                    js.s2(Q5, 2);
                } catch (Exception unused) {
                } catch (Throwable th) {
                    f();
                    throw th;
                }
                f();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean a(h hVar) {
        int id = hVar.getId();
        HashSet hashSet = (HashSet) this.f1560n;
        if (hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        h hVar2 = (h) ((HashMap) this.f1559m).get(Integer.valueOf(c()));
        if (hVar2 != null) {
            e(hVar2, false);
        }
        boolean add = hashSet.add(Integer.valueOf(id));
        if (!hVar.isChecked()) {
            hVar.setChecked(true);
        }
        return add;
    }

    public ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.f1560n);
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof h) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int c() {
        if (this.f1557k) {
            HashSet hashSet = (HashSet) this.f1560n;
            if (!hashSet.isEmpty()) {
                return ((Integer) hashSet.iterator().next()).intValue();
            }
            return -1;
        }
        return -1;
    }

    public void d() {
        f5.h hVar = (f5.h) this.f1561o;
        if (hVar != null) {
            new HashSet((HashSet) this.f1560n);
            ChipGroup chipGroup = (ChipGroup) hVar.f21401l;
            B2.i iVar = chipGroup.f16157q;
            if (iVar != null) {
                chipGroup.f16158r.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((I0.j) iVar).f1536l;
                if (chipGroup2.f16158r.f1557k) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public boolean e(h hVar, boolean z5) {
        int id = hVar.getId();
        HashSet hashSet = (HashSet) this.f1560n;
        if (!hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z5 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            hVar.setChecked(true);
            return false;
        }
        boolean remove = hashSet.remove(Integer.valueOf(id));
        if (hVar.isChecked()) {
            hVar.setChecked(false);
        }
        return remove;
    }

    public void f() {
        synchronized (this.f1561o) {
            try {
                if (!((Gs) this.f1559m).a()) {
                    if (((Gs) this.f1559m).f()) {
                    }
                    Binder.flushPendingCommands();
                }
                ((Gs) this.f1559m).k();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0057a() {
        this.f1559m = new HashMap();
        this.f1560n = new HashSet();
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
    }
}
