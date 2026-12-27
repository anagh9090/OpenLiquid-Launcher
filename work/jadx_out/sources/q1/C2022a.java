package q1;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.widget.ImageView;
import p1.C2003a;

/* renamed from: q1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2022a implements InterfaceC2024c, InterfaceC2025d {
    @Override // q1.InterfaceC2024c
    public boolean a(Object obj, C2003a c2003a) {
        Drawable drawable = (Drawable) obj;
        ImageView imageView = c2003a.f23418k;
        Drawable drawable2 = imageView.getDrawable();
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        transitionDrawable.setCrossFadeEnabled(false);
        transitionDrawable.startTransition(180);
        imageView.setImageDrawable(transitionDrawable);
        return true;
    }

    @Override // q1.InterfaceC2025d
    public InterfaceC2024c j(int i6) {
        return C2023b.f23471k;
    }
}
