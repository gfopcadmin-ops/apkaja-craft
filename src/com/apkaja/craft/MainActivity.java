package com.apkaja.craft;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Panduan Craft - APK Aja (com.apkaja.craft)
 * Panduan offline resep crafting & enchant untuk Minecraft (Bedrock/PE).
 * Pencarian instan, tanpa iklan, tanpa izin, tanpa internet.
 * Bukan produk resmi Mojang/Microsoft; Minecraft adalah merek dagang pemiliknya.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1B14;
    private static final int CARD = 0xFF14291F;
    private static final int ACCENT = 0xFF2ECC71;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;

    /** nama|bahan|cara */
    private static final String[] RESEP = {
            "Papan Kayu (Planks)|1 Batang Kayu (log)|Taruh 1 batang kayu di grid crafting (2x2 atau meja kerajinan) \u2192 4 papan.",
            "Tongkat (Stick)|2 Papan Kayu|Susun 2 papan secara vertikal \u2192 4 tongkat.",
            "Meja Kerajinan (Crafting Table)|4 Papan Kayu|Isi keempat slot grid 2x2 \u2192 1 meja kerajinan (buka 3x3).",
            "Obor (Torch)|1 Batu Bara atau Arang + 1 Tongkat|Batu bara di atas tongkat \u2192 4 obor.",
            "Tungku (Furnace)|8 Batu (Cobblestone)|8 batu mengelilingi grid 3x3, slot tengah kosong \u2192 1 tungku.",
            "Peti (Chest)|8 Papan Kayu|8 papan mengelilingi grid 3x3, slot tengah kosong \u2192 1 peti.",
            "Pintu Kayu (Wooden Door)|6 Papan Kayu|2 kolom \u00d7 3 baris papan \u2192 3 pintu.",
            "Kasur (Bed)|3 Wol warna sama + 3 Papan Kayu|3 wol di baris atas, 3 papan di baris bawah \u2192 1 kasur.",
            "Pedang (Sword)|2 bahan (Papan/Batu/Besi/Berlian/Emas) + 1 Tongkat|2 bahan vertikal di atas, 1 tongkat di bawahnya \u2192 1 pedang.",
            "Kapak (Axe)|3 bahan + 2 Tongkat|Bentuk kapak: 3 bahan di baris atas-kiri, 2 tongkat vertikal di bawahnya.",
            "Cangkul (Hoe)|2 bahan + 2 Tongkat|2 bahan mendatar di baris atas, 2 tongkat vertikal di bawah bahan kanan.",
            "Sekop (Shovel)|1 bahan + 2 Tongkat|1 bahan di atas, 2 tongkat vertikal di bawahnya.",
            "Helm (Helmet)|5 bahan (Besi/Berlian/Emas)|Bentuk huruf U di 2 baris atas: 3 bahan + 2 bahan di kiri-kanan.",
            "Rompi Zirah (Chestplate)|8 bahan|Isi 8 slot mengelilingi grid 3x3 (semua kecuali tengah).",
            "Celana Zirah (Leggings)|7 bahan|Baris atas 3 bahan, baris tengah 2 bahan (kiri & kanan), baris bawah 2 bahan (kiri & kanan) \u2192 1 celana zirah.",
            "Sepatu (Boots)|4 bahan|2 bahan di baris tengah, 2 bahan di baris bawah (kiri dan kanan) \u2192 sepasang sepatu.",
            "Ember (Bucket)|3 Batang Besi|3 besi membentuk huruf V \u2192 1 ember.",
            "Kompas (Compass)|4 Batang Besi + 1 Redstone|4 besi di kiri-kanan-atas-bawah, redstone di slot tengah \u2192 1 kompas.",
            "TNT|5 Mesiu + 4 Pasir|Selang-seling: pasir di 4 sudut, mesiu di 4 sisi + 1 di tengah \u2192 1 TNT.",
            "Busur (Bow)|3 Tongkat + 3 Senar|Susun 3 tongkat membentuk lengkung (atas-tengah-bawah) dan 3 senar di kolom lurusnya \u2192 1 busur.",
            "Panah (Arrow)|1 Flint + 1 Tongkat + 1 Bulu|Flint di atas, tongkat di tengah, bulu di bawah \u2192 4 panah.",
            "Perahu (Boat)|5 Papan Kayu|Bentuk huruf U: 3 papan di bawah, 2 papan di kiri-kanan tengah \u2192 1 perahu.",
            "Rel (Rail)|6 Batang Besi + 1 Tongkat|2 kolom besi vertikal di kiri-kanan, tongkat di tengah \u2192 16 rel.",
            "Roti (Bread)|3 Gandum|3 gandum mendatar \u2192 1 roti.",
            "Kue (Cake)|3 Susu + 2 Gula + 1 Telur + 3 Gandum|3 susu di baris atas, gula-telur-gula di baris tengah, 3 gandum di baris bawah.",
            "Kertas (Paper)|3 Tebu (Sugar Cane)|3 tebu mendatar \u2192 3 kertas.",
            "Buku (Book)|3 Kertas + 1 Kulit|3 kertas mendatar, 1 kulit di tengah bawah \u2192 1 buku.",
            "Rak Buku (Bookshelf)|6 Papan Kayu + 3 Buku|3 buku di baris tengah, 3 papan di baris atas dan 3 papan di baris bawah.",
            "Gula (Sugar)|1 Tebu|1 tebu di grid crafting \u2192 1 gula.",
            "Blok Batu Bata (Bricks)|4 Batu Bata|Isi 4 slot grid 2x2 dengan batu bata (Brick) \u2192 1 blok batu bata."
    };

    /** nama|efek|level maks */
    private static final String[] ENCHANT = {
            "Ketajaman (Sharpness)|Menambah damage serangan pedang/kapak.|V",
            "Efisiensi (Efficiency)|Mempercepat menambang dan menebang kayu.|V",
            "Keawetan (Unbreaking)|Peluang durabilitas alat tidak berkurang saat dipakai.|III",
            "Keberuntungan (Fortune)|Menambah hasil dari bijih, tanaman, dan sejenisnya.|III",
            "Sentuhan Sutra (Silk Touch)|Blok diambil utuh sesuai aslinya (kaca, rumput, bijih).|I",
            "Perlindungan (Protection)|Mengurangi damage serangan dan lingkungan.|IV",
            "Kekuatan (Power)|Menambah damage panah busur.|V",
            "Tak Terbatas (Infinity)|Panah tidak berkurang selama masih ada 1 panah di inventori.|I",
            "Perbaikan (Mending)|Memperbaiki alat dengan XP yang kamu dapat.|I",
            "Aspek Api (Fire Aspect)|Serangan membakar target beberapa saat.|II",
            "Rampasan (Looting)|Menambah jumlah drop dari mob dan peti.|III",
            "Pernapasan (Respiration)|Memperpanjang waktu menyelam di air.|III",
            "Duri (Thorns)|Memantulkan sebagian damage ke penyerang.|III",
            "Jatuh Ringan (Feather Falling)|Mengurangi damage akibat jatuh (khusus sepatu).|IV"
    };

    private EditText inSearch;
    private LinearLayout listResep, listEnchant;
    private TextView tvCountResep, tvCountEnchant;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Panduan Craft", GOLD, 23, true));
        root.addView(label("Resep crafting & enchant Minecraft (PE/Bedrock) \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        LinearLayout searchBox = new LinearLayout(this);
        searchBox.setOrientation(LinearLayout.HORIZONTAL);
        searchBox.setBackground(round(CARD, 0, 16));
        searchBox.setPadding(dp(12), dp(4), dp(12), dp(4));
        LinearLayout.LayoutParams sblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sblp.topMargin = dp(16);
        root.addView(searchBox, sblp);
        inSearch = new EditText(this);
        inSearch.setHint("Cari resep atau enchant\u2026 (mis. pedang, obor, mending)");
        inSearch.setHintTextColor(0xFF6B8579);
        inSearch.setTextColor(TEXT);
        inSearch.setTextSize(15);
        inSearch.setSingleLine(true);
        inSearch.setInputType(InputType.TYPE_CLASS_TEXT);
        inSearch.setBackgroundColor(0x00000000);
        searchBox.addView(inSearch, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));

        tvCountResep = label("", GOLD, 13, true);
        LinearLayout.LayoutParams crlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        crlp.topMargin = dp(18);
        root.addView(tvCountResep, crlp);
        listResep = new LinearLayout(this);
        listResep.setOrientation(LinearLayout.VERTICAL);
        root.addView(listResep);

        tvCountEnchant = label("", GOLD, 13, true);
        LinearLayout.LayoutParams celp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        celp.topMargin = dp(16);
        root.addView(tvCountEnchant, celp);
        listEnchant = new LinearLayout(this);
        listEnchant.setOrientation(LinearLayout.VERTICAL);
        root.addView(listEnchant);

        TextView note = label("Cara dapat enchant: meja enchant (dengan lapis & level XP), buku enchant + anvil, atau tukar dengan villager pustakawan. "
                + "Aplikasi ini panduan tidak resmi; Minecraft adalah merek dagang Mojang/Microsoft. Resep bisa berbeda antarversi \u2014 cek ulang di game.", 0xFFB8C7BF, 11, false);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(18);
        root.addView(note, nlp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(12);
        root.addView(footer, flp);

        setContentView(sv);

        inSearch.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            public void onTextChanged(CharSequence s, int start, int before, int count) { }
            public void afterTextChanged(Editable s) { render(s.toString()); }
        });
        render("");
    }

    private View itemCard(String title, String line1, String line2) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setBackground(round(CARD, 0, 16));
        c.setPadding(dp(14), dp(12), dp(14), dp(12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(8);
        c.setLayoutParams(lp);
        c.addView(label(title, TEXT, 15, true));
        TextView t1 = label(line1, ACCENT, 13, false);
        LinearLayout.LayoutParams t1lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        t1lp.topMargin = dp(4);
        c.addView(t1, t1lp);
        TextView t2 = label(line2, MUTED, 13, false);
        t2.setLineSpacing(dp(2), 1f);
        LinearLayout.LayoutParams t2lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        t2lp.topMargin = dp(3);
        c.addView(t2, t2lp);
        return c;
    }

    private void render(String q) {
        String key = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);
        listResep.removeAllViews();
        listEnchant.removeAllViews();
        int nr = 0, ne = 0;
        List<String> rq = new ArrayList<String>();
        rq.add("tidak ada hasil");

        for (String row : RESEP) {
            String[] p = row.split("\\|");
            if (p.length < 3 || p[1].trim().isEmpty()) continue;
            String all = (p[0] + " " + p[1] + " " + p[2]).toLowerCase(Locale.ROOT);
            if (key.isEmpty() || all.contains(key)) {
                listResep.addView(itemCard(p[0], "Bahan: " + p[1], p[2]));
                nr++;
            }
        }
        for (String row : ENCHANT) {
            String[] p = row.split("\\|");
            if (p.length < 3) continue;
            String all = (p[0] + " " + p[1] + " " + p[2]).toLowerCase(Locale.ROOT);
            if (key.isEmpty() || all.contains(key)) {
                listEnchant.addView(itemCard(p[0], "Level maks: " + p[2], p[1]));
                ne++;
            }
        }
        tvCountResep.setText("Resep crafting (" + nr + ")");
        tvCountEnchant.setText("Enchant (" + ne + ")");
        if (nr == 0) {
            listResep.addView(label("Tidak ada resep yang cocok dengan \u201c" + q.trim() + "\u201d.", MUTED, 13, false));
        }
        if (ne == 0) {
            listEnchant.addView(label("Tidak ada enchant yang cocok.", MUTED, 13, false));
        }
    }
}