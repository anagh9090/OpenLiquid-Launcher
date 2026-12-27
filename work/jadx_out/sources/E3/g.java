package E3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.List;

/* loaded from: classes.dex */
public final class g extends BaseAdapter {

    /* renamed from: k, reason: collision with root package name */
    public List f1122k;

    @Override // android.widget.Adapter
    public final int getCount() {
        List list = this.f1122k;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i6) {
        List list = this.f1122k;
        if (list != null) {
            return (Integer) list.get(i6);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = Up.g(viewGroup, R.layout.item_icon, viewGroup, false);
            view.setTag(new f((AppCompatImageView) view.findViewById(R.id.icon_choose)));
        }
        f fVar = (f) view.getTag();
        com.bumptech.glide.c.h(fVar.f1121a).r((Integer) this.f1122k.get(i6)).S(fVar.f1121a);
        return view;
    }
}
