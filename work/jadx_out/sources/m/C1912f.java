package m;

import android.content.Context;
import android.view.View;
import com.google.android.renderscript.R;
import l.MenuC1884k;
import l.SubMenuC1873C;

/* renamed from: m.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1912f extends l.u {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f22507l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1922k f22508m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1912f(C1922k c1922k, Context context, MenuC1884k menuC1884k, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, menuC1884k, true);
        this.f22508m = c1922k;
        this.f22252f = 8388613;
        androidx.media.j jVar = c1922k.f22535H;
        this.f22253h = jVar;
        l.s sVar = this.f22254i;
        if (sVar != null) {
            sVar.g(jVar);
        }
    }

    @Override // l.u
    public final void c() {
        switch (this.f22507l) {
            case 0:
                C1922k c1922k = this.f22508m;
                c1922k.f22532E = null;
                c1922k.f22536I = 0;
                super.c();
                return;
            default:
                C1922k c1922k2 = this.f22508m;
                MenuC1884k menuC1884k = c1922k2.f22539m;
                if (menuC1884k != null) {
                    menuC1884k.c(true);
                }
                c1922k2.f22531D = null;
                super.c();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1912f(C1922k c1922k, Context context, SubMenuC1873C subMenuC1873C, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, subMenuC1873C, false);
        this.f22508m = c1922k;
        if ((subMenuC1873C.f22119K.f22215H & 32) != 32) {
            View view2 = c1922k.f22546t;
            this.e = view2 == null ? (View) c1922k.f22544r : view2;
        }
        androidx.media.j jVar = c1922k.f22535H;
        this.f22253h = jVar;
        l.s sVar = this.f22254i;
        if (sVar != null) {
            sVar.g(jVar);
        }
    }
}
