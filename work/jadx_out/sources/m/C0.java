package m;

import android.R;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f22349a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f22350b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f22351c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f22352d;
    public final ImageView e;

    public C0(View view) {
        this.f22349a = (TextView) view.findViewById(R.id.text1);
        this.f22350b = (TextView) view.findViewById(R.id.text2);
        this.f22351c = (ImageView) view.findViewById(R.id.icon1);
        this.f22352d = (ImageView) view.findViewById(R.id.icon2);
        this.e = (ImageView) view.findViewById(com.google.android.renderscript.R.id.edit_query);
    }
}
