package E3;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.wallpaper.SmoothFrameLayout;
import r0.e0;

/* loaded from: classes.dex */
public final class q extends e0 implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final SmoothFrameLayout f1174E;

    /* renamed from: F, reason: collision with root package name */
    public final AppCompatImageView f1175F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ t f1176G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, View view) {
        super(view);
        this.f1176G = tVar;
        this.f1174E = (SmoothFrameLayout) view.findViewById(R.id.smooth_add_container);
        this.f1175F = (AppCompatImageView) view.findViewById(R.id.iv_wallpaper_add_icon);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        t tVar = this.f1176G;
        if (tVar.f1189v != null && h() != -1) {
            WallpaperActivity wallpaperActivity = tVar.f1189v;
            androidx.activity.result.c cVar = wallpaperActivity.f19975D0;
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            try {
                cVar.Y(intent);
            } catch (ActivityNotFoundException unused) {
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                intent2.setType("image/*");
                intent2.addCategory("android.intent.category.OPENABLE");
                try {
                    cVar.Y(intent2);
                } catch (Throwable th) {
                    th.getMessage();
                    Toast.makeText(wallpaperActivity, R.string.wallpaper_load_failed_toast, 0).show();
                }
            }
        }
    }
}
