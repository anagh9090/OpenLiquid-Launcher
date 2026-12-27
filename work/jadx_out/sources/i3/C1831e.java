package i3;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.ArrayList;
import java.util.Objects;
import k0.AbstractC1854a;
import r0.AbstractC2049D;
import r0.e0;

/* renamed from: i3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1831e extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final Launcher f21846n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f21847o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public String f21848p;

    /* renamed from: q, reason: collision with root package name */
    public com.luutinhit.launcher6.appslibrary.h f21849q;

    public C1831e(Launcher launcher) {
        this.f21846n = launcher;
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        ArrayList arrayList = this.f21847o;
        if (arrayList != null) {
            return arrayList.size() + 1;
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        if (i6 == 0) {
            return 0;
        }
        return 1;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        if (e0Var instanceof C1829c) {
            C1829c c1829c = (C1829c) e0Var;
            c1829c.f21844E.setText(this.f21848p);
            c1829c.f23681k.setOnClickListener(new C3.b(12, this));
            return;
        }
        if (e0Var instanceof C1830d) {
            C1830d c1830d = (C1830d) e0Var;
            BubbleTextView bubbleTextView = c1830d.f21845E;
            ArrayList arrayList = this.f21847o;
            int i7 = i6 - 1;
            bubbleTextView.setTag(arrayList.get(i7));
            c1830d.f21845E.k0((C1558c) arrayList.get(i7));
            BubbleTextView bubbleTextView2 = c1830d.f21845E;
            Launcher launcher = this.f21846n;
            Objects.requireNonNull(launcher);
            bubbleTextView2.setOnClickListener(new C3.b(13, launcher));
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [i3.d, r0.e0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [r0.e0, i3.c] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            View g = Up.g(viewGroup, R.layout.apps_library_folder_header, viewGroup, false);
            ?? e0Var = new e0(g);
            e0Var.f21844E = (TextViewCustomFont) g;
            return e0Var;
        }
        if (i6 == 1) {
            View g5 = Up.g(viewGroup, R.layout.apps_library_folder_item, viewGroup, false);
            ?? e0Var2 = new e0(g5);
            if (g5 instanceof BubbleTextView) {
                e0Var2.f21845E = (BubbleTextView) g5;
            }
            return e0Var2;
        }
        throw new RuntimeException(AbstractC1854a.n(i6, "No match for ", "."));
    }
}
