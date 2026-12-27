package m;

import android.database.DataSetObserver;

/* renamed from: m.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1934q extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1941u f22605b;

    public /* synthetic */ C1934q(C1941u c1941u, int i6) {
        this.f22604a = i6;
        this.f22605b = c1941u;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int size;
        switch (this.f22604a) {
            case 0:
                super.onChanged();
                this.f22605b.f22627k.notifyDataSetChanged();
                return;
            default:
                super.onChanged();
                C1941u c1941u = this.f22605b;
                if (c1941u.f22627k.getCount() > 0) {
                    c1941u.f22631o.setEnabled(true);
                } else {
                    c1941u.f22631o.setEnabled(false);
                }
                int e = c1941u.f22627k.f22614k.e();
                C1932p c1932p = c1941u.f22627k.f22614k;
                synchronized (c1932p.f22597a) {
                    c1932p.b();
                    size = c1932p.f22599c.size();
                }
                if (e != 1 && (e <= 1 || size <= 0)) {
                    c1941u.f22633q.setVisibility(8);
                    if (c1941u.f22633q.getVisibility() == 0) {
                        c1941u.f22629m.setBackgroundDrawable(c1941u.f22630n);
                        return;
                    } else {
                        c1941u.f22629m.setBackgroundDrawable(null);
                        return;
                    }
                }
                c1941u.f22633q.setVisibility(0);
                c1941u.f22627k.f22614k.f();
                c1941u.getContext().getPackageManager();
                throw null;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.f22604a) {
            case 0:
                super.onInvalidated();
                this.f22605b.f22627k.notifyDataSetInvalidated();
                return;
            default:
                super.onInvalidated();
                return;
        }
    }
}
