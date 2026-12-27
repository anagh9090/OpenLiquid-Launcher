package com.luutinhit.launcherios.cropper;

import G3.h;
import G3.j;
import G3.m;
import G3.q;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.d;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.activity.BaseActivity;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class CropImageActivity extends BaseActivity implements q, m, View.OnClickListener {

    /* renamed from: K, reason: collision with root package name */
    public CropImageView f20100K;

    /* renamed from: L, reason: collision with root package name */
    public Uri f20101L;

    /* renamed from: M, reason: collision with root package name */
    public j f20102M;

    public final void L(Uri uri, Exception exc, int i6) {
        int i7;
        if (exc == null) {
            i7 = -1;
        } else {
            i7 = 204;
        }
        h hVar = new h(this.f20100K.getImageUri(), uri, exc, this.f20100K.getCropPoints(), this.f20100K.getCropRect(), this.f20100K.getWholeImageRect(), this.f20100K.getRotatedDegrees(), i6);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", hVar);
        setResult(i7, intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        Uri uri;
        String action;
        super.onActivityResult(i6, i7, intent);
        if (i6 == 200) {
            if (i7 == 0) {
                setResult(0);
                finish();
            }
            if (i7 == -1) {
                if (intent != null && intent.getData() != null && (((action = intent.getAction()) == null || !action.equals("android.media.action.IMAGE_CAPTURE")) && intent.getData() != null)) {
                    uri = intent.getData();
                } else {
                    File externalCacheDir = getExternalCacheDir();
                    if (externalCacheDir != null) {
                        uri = Uri.fromFile(new File(externalCacheDir.getPath(), "pickImageResult.jpeg"));
                    } else {
                        uri = null;
                    }
                }
                this.f20101L = uri;
                if (i.t(this, uri)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f20100K.setImageUriAsync(this.f20101L);
                }
            }
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        setResult(0);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        if (view != null && view.getId() == R.id.ok_crop_button) {
            j jVar = this.f20102M;
            if (jVar.f1357V) {
                L(null, null, 1);
                return;
            }
            Uri uri = jVar.f1352Q;
            if (uri == null || uri.equals(Uri.EMPTY)) {
                try {
                    Bitmap.CompressFormat compressFormat = this.f20102M.f1353R;
                    if (compressFormat == Bitmap.CompressFormat.JPEG) {
                        str = ".jpg";
                    } else if (compressFormat == Bitmap.CompressFormat.PNG) {
                        str = ".png";
                    } else {
                        str = ".webp";
                    }
                    uri = Uri.fromFile(File.createTempFile("cropped", str, getCacheDir()));
                } catch (IOException e) {
                    throw new RuntimeException("Failed to create temp file for output image", e);
                }
            }
            Uri uri2 = uri;
            CropImageView cropImageView = this.f20100K;
            j jVar2 = this.f20102M;
            Bitmap.CompressFormat compressFormat2 = jVar2.f1353R;
            int i6 = jVar2.f1354S;
            int i7 = jVar2.f1355T;
            int i8 = jVar2.f1356U;
            int i9 = jVar2.f1367g0;
            if (cropImageView.f20111H != null) {
                cropImageView.h(i7, i8, i9, uri2, compressFormat2, i6);
                return;
            }
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        super.onCreate(bundle);
        setContentView(R.layout.crop_image_activity);
        this.f20100K = (CropImageView) findViewById(R.id.cropImageView);
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        this.f20101L = (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
        j jVar = (j) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        this.f20102M = jVar;
        if (jVar != null && !TextUtils.isEmpty(jVar.f1350O)) {
            CharSequence charSequence = this.f20102M.f1350O;
            TextView textView = this.f19693H;
            if (textView != null) {
                textView.setText(charSequence);
            }
        } else {
            K(R.string.pick_image);
        }
        if (bundle == null) {
            Uri uri = this.f20101L;
            if (uri != null && !uri.equals(Uri.EMPTY)) {
                if (i.t(this, this.f20101L)) {
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                } else {
                    this.f20100K.setImageUriAsync(this.f20101L);
                }
            } else if (i.s(this)) {
                requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
            } else {
                i.L(this);
            }
        }
        View findViewById = findViewById(R.id.ok_crop_button);
        findViewById.setOnClickListener(this);
        boolean F4 = d.F(this);
        View findViewById2 = findViewById(R.id.root_layout);
        H(findViewById2, !F4);
        I(F4);
        if (findViewById2 != null) {
            if (F4) {
                i7 = R.color.activity_background_dark;
            } else {
                i7 = R.color.activity_background;
            }
            findViewById2.setBackgroundColor(i.l(this, i7));
        }
        if (findViewById instanceof TextView) {
            TextView textView2 = (TextView) findViewById;
            if (F4) {
                i6 = R.color.smooth_dialog_accent_dark;
            } else {
                i6 = R.color.smooth_dialog_accent_light;
            }
            textView2.setTextColor(i.l(this, i6));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 201) {
            Uri uri = this.f20101L;
            if (uri != null && iArr.length > 0 && iArr[0] == 0) {
                this.f20100K.setImageUriAsync(uri);
            } else {
                Toast.makeText(this, R.string.crop_image_activity_no_permissions, 1).show();
                setResult(0);
                finish();
            }
        }
        if (i6 == 2011) {
            i.L(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f20100K.setOnSetImageUriCompleteListener(this);
        this.f20100K.setOnCropImageCompleteListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f20100K.setOnSetImageUriCompleteListener(null);
        this.f20100K.setOnCropImageCompleteListener(null);
    }
}
