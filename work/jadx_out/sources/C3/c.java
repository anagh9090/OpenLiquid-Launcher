package C3;

import android.view.View;
import android.widget.TextView;
import com.google.android.renderscript.R;
import r0.e0;

/* loaded from: classes.dex */
public final class c extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final View f743E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f744F;

    /* renamed from: G, reason: collision with root package name */
    public final TextView f745G;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ d f746H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, View view) {
        super(view);
        this.f746H = dVar;
        this.f743E = view.findViewById(R.id.event_color);
        this.f744F = (TextView) view.findViewById(R.id.event_name);
        this.f745G = (TextView) view.findViewById(R.id.event_time);
        view.setOnClickListener(new b(0, this));
    }
}
