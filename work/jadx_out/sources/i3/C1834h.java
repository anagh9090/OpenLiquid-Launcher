package i3;

import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import r0.e0;

/* renamed from: i3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1834h extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final TextViewCustomFont f21852E;

    /* renamed from: F, reason: collision with root package name */
    public final BubbleTextView f21853F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ C1835i f21854G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1834h(C1835i c1835i, View view) {
        super(view);
        this.f21854G = c1835i;
        this.f21852E = (TextViewCustomFont) view.findViewById(R.id.text);
        this.f21853F = (BubbleTextView) view.findViewById(R.id.icon);
    }
}
