package i3;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.appslibrary.AppsLibraryItemFull;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* renamed from: i3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1828b extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f21843n;

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f21843n;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        C1827a c1827a = (C1827a) e0Var;
        j3.b bVar = (j3.b) this.f21843n.get(i6);
        c1827a.f21842E.setTitle(bVar.f21892a);
        c1827a.f21842E.i0(bVar.f21893b, bVar.f21894c);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [r0.e0, i3.a] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        View g = Up.g(viewGroup, R.layout.apps_library_item, viewGroup, false);
        ?? e0Var = new e0(g);
        if (g instanceof AppsLibraryItemFull) {
            e0Var.f21842E = (AppsLibraryItemFull) g;
        }
        return e0Var;
    }
}
