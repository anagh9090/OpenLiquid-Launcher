package com.luutinhit.wallpaper.livewallpaper;

import android.service.wallpaper.WallpaperService;
import com.luutinhit.wallpaper.glwallpaperservice.GLWallpaperService;

/* loaded from: classes.dex */
public class LiveWallpaperService extends GLWallpaperService {

    /* renamed from: k, reason: collision with root package name */
    public int f20753k = 0;

    @Override // com.luutinhit.wallpaper.glwallpaperservice.GLWallpaperService, android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new d(this);
    }
}
