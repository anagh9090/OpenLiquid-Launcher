package l;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* renamed from: l.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1880g implements w, AdapterView.OnItemClickListener {

    /* renamed from: k, reason: collision with root package name */
    public Context f22168k;

    /* renamed from: l, reason: collision with root package name */
    public LayoutInflater f22169l;

    /* renamed from: m, reason: collision with root package name */
    public MenuC1884k f22170m;

    /* renamed from: n, reason: collision with root package name */
    public ExpandedMenuView f22171n;

    /* renamed from: o, reason: collision with root package name */
    public v f22172o;

    /* renamed from: p, reason: collision with root package name */
    public C1879f f22173p;

    public C1880g(ContextWrapper contextWrapper) {
        this.f22168k = contextWrapper;
        this.f22169l = LayoutInflater.from(contextWrapper);
    }

    @Override // l.w
    public final void b(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f22171n.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // l.w
    public final void d() {
        C1879f c1879f = this.f22173p;
        if (c1879f != null) {
            c1879f.notifyDataSetChanged();
        }
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
        v vVar = this.f22172o;
        if (vVar != null) {
            vVar.e(menuC1884k, z5);
        }
    }

    @Override // l.w
    public final void g(v vVar) {
        throw null;
    }

    @Override // l.w
    public final int getId() {
        return 0;
    }

    @Override // l.w
    public final boolean h(m mVar) {
        return false;
    }

    @Override // l.w
    public final void i(Context context, MenuC1884k menuC1884k) {
        if (this.f22168k != null) {
            this.f22168k = context;
            if (this.f22169l == null) {
                this.f22169l = LayoutInflater.from(context);
            }
        }
        this.f22170m = menuC1884k;
        C1879f c1879f = this.f22173p;
        if (c1879f != null) {
            c1879f.notifyDataSetChanged();
        }
    }

    @Override // l.w
    public final boolean j() {
        return false;
    }

    @Override // l.w
    public final Parcelable k() {
        if (this.f22171n == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f22171n;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.content.DialogInterface$OnClickListener, l.v, java.lang.Object, l.l, android.content.DialogInterface$OnDismissListener] */
    @Override // l.w
    public final boolean l(SubMenuC1873C subMenuC1873C) {
        if (!subMenuC1873C.hasVisibleItems()) {
            return false;
        }
        ?? obj = new Object();
        obj.f22205k = subMenuC1873C;
        Context context = subMenuC1873C.f22189k;
        E1.h hVar = new E1.h(context);
        androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar.f1071l;
        C1880g c1880g = new C1880g(dVar.f4877a);
        obj.f22207m = c1880g;
        c1880g.f22172o = obj;
        subMenuC1873C.b(c1880g, context);
        C1880g c1880g2 = obj.f22207m;
        if (c1880g2.f22173p == null) {
            c1880g2.f22173p = new C1879f(c1880g2);
        }
        dVar.f4883i = c1880g2.f22173p;
        dVar.f4884j = obj;
        View view = subMenuC1873C.f22203y;
        if (view != null) {
            dVar.e = view;
        } else {
            dVar.f4879c = subMenuC1873C.f22202x;
            dVar.f4880d = subMenuC1873C.f22201w;
        }
        dVar.f4882h = obj;
        androidx.appcompat.app.h f6 = hVar.f();
        obj.f22206l = f6;
        f6.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.f22206l.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.f22206l.show();
        v vVar = this.f22172o;
        if (vVar != null) {
            vVar.q(subMenuC1873C);
            return true;
        }
        return true;
    }

    @Override // l.w
    public final boolean m(m mVar) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        this.f22170m.q(this.f22173p.getItem(i6), this, 0);
    }
}
