package y3;

import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.util.recyclerviewbouncy.BouncyRecyclerView;
import r0.AbstractC2053H;

/* loaded from: classes.dex */
public final class c extends AbstractC2053H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BouncyRecyclerView f25134a;

    public c(BouncyRecyclerView bouncyRecyclerView) {
        this.f25134a = bouncyRecyclerView;
    }

    @Override // r0.AbstractC2053H
    public final EdgeEffect a(RecyclerView recyclerView, int i6) {
        I4.d.e(recyclerView, "recyclerView");
        return new C2254b(this.f25134a, i6, recyclerView.getContext());
    }
}
