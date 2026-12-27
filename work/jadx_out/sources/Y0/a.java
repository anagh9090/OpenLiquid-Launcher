package Y0;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f4095c = {"_data"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f4096d = {"_data"};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4097a;

    /* renamed from: b, reason: collision with root package name */
    public final ContentResolver f4098b;

    public /* synthetic */ a(ContentResolver contentResolver, int i6) {
        this.f4097a = i6;
        this.f4098b = contentResolver;
    }

    @Override // Y0.c
    public final Cursor a(Uri uri) {
        switch (this.f4097a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f4098b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f4095c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f4098b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f4096d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
