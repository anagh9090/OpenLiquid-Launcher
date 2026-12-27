package M3;

import android.view.View;
import com.luutinhit.launcher6.BubbleTextView;
import r0.e0;

/* loaded from: classes.dex */
public final class j extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final BubbleTextView f2154E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ k f2155F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, View view) {
        super(view);
        this.f2155F = kVar;
        this.f2154E = (BubbleTextView) view;
        view.setOnClickListener(new C3.b(4, this));
    }
}
