package r0;

import android.view.View;
import java.util.List;

/* renamed from: r0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2087v {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23853a;

    /* renamed from: b, reason: collision with root package name */
    public int f23854b;

    /* renamed from: c, reason: collision with root package name */
    public int f23855c;

    /* renamed from: d, reason: collision with root package name */
    public int f23856d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f23857f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f23858h;

    /* renamed from: i, reason: collision with root package name */
    public int f23859i;

    /* renamed from: j, reason: collision with root package name */
    public int f23860j;

    /* renamed from: k, reason: collision with root package name */
    public List f23861k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23862l;

    public final void a(View view) {
        int j6;
        int size = this.f23861k.size();
        View view2 = null;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < size; i7++) {
            View view3 = ((e0) this.f23861k.get(i7)).f23681k;
            C2058M c2058m = (C2058M) view3.getLayoutParams();
            if (view3 != view && !c2058m.f23611a.w() && (j6 = (c2058m.f23611a.j() - this.f23856d) * this.e) >= 0 && j6 < i6) {
                view2 = view3;
                if (j6 == 0) {
                    break;
                } else {
                    i6 = j6;
                }
            }
        }
        if (view2 == null) {
            this.f23856d = -1;
        } else {
            this.f23856d = ((C2058M) view2.getLayoutParams()).f23611a.j();
        }
    }

    public final View b(C2065U c2065u) {
        List list = this.f23861k;
        if (list != null) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = ((e0) this.f23861k.get(i6)).f23681k;
                C2058M c2058m = (C2058M) view.getLayoutParams();
                if (!c2058m.f23611a.w() && this.f23856d == c2058m.f23611a.j()) {
                    a(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = c2065u.k(this.f23856d, Long.MAX_VALUE).f23681k;
        this.f23856d += this.e;
        return view2;
    }
}
