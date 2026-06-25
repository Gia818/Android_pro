package com.example.ershisi_jieqi.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ershisi_jieqi.model.Recipe;
import com.example.ershisi_jieqi.model.DailyRecord;
import com.example.ershisi_jieqi.model.SolarTerm;
import com.example.ershisi_jieqi.model.User;

import java.util.ArrayList;
import java.util.List;

public class SolarTermDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "solar_terms.db";
    private static final int DATABASE_VERSION = 4;

    private static final String TABLE_USERS = "users";
    private static final String TABLE_SOLAR_TERMS = "solar_terms";
    private static final String TABLE_FAVORITES = "favorites";
    private static final String TABLE_RECIPES = "recipes";
    private static final String TABLE_RECIPE_FAVORITES = "recipe_favorites";
    private static final String TABLE_DAILY_RECORDS = "daily_records";

    public SolarTermDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "username TEXT UNIQUE NOT NULL,"
                + "password TEXT NOT NULL,"
                + "created_at INTEGER"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_SOLAR_TERMS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "pinyin TEXT,"
                + "image_url TEXT,"
                + "solar_longitude INTEGER,"
                + "gregorian_date TEXT,"
                + "meaning TEXT,"
                + "climate_features TEXT,"
                + "description TEXT,"
                + "customs TEXT,"
                + "health_tips TEXT,"
                + "season TEXT,"
                + "sort_order INTEGER"
                + ")");

        db.execSQL("CREATE TABLE " + TABLE_FAVORITES + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "user_id INTEGER,"
                + "term_id INTEGER,"
                + "created_at INTEGER,"
                + "FOREIGN KEY (user_id) REFERENCES " + TABLE_USERS + "(id),"
                + "FOREIGN KEY (term_id) REFERENCES " + TABLE_SOLAR_TERMS + "(id)"
                + ")");

        createRecipeTables(db);
        createDailyRecordTable(db);
        insertAllSolarTerms(db);
        insertAllRecipes(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            createRecipeTables(db);
            insertAllRecipes(db);
        }
        if (oldVersion < 3) {
            db.execSQL("DELETE FROM " + TABLE_SOLAR_TERMS);
            db.execSQL("DELETE FROM " + TABLE_RECIPES);
            insertAllSolarTerms(db);
            insertAllRecipes(db);
        }
        if (oldVersion < 4) {
            createDailyRecordTable(db);
        }
    }

    private void createRecipeTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_RECIPES + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "term_id INTEGER,"
                + "term_name TEXT,"
                + "image_url TEXT,"
                + "description TEXT,"
                + "ingredients TEXT,"
                + "steps TEXT,"
                + "season TEXT,"
                + "sort_order INTEGER"
                + ")");

        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_RECIPE_FAVORITES + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "user_id INTEGER,"
                + "recipe_id INTEGER,"
                + "created_at INTEGER,"
                + "FOREIGN KEY (user_id) REFERENCES " + TABLE_USERS + "(id),"
                + "FOREIGN KEY (recipe_id) REFERENCES " + TABLE_RECIPES + "(id)"
                + ")");
    }

    private void createDailyRecordTable(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_DAILY_RECORDS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "user_id INTEGER NOT NULL,"
                + "record_date TEXT NOT NULL,"
                + "diary TEXT,"
                + "water_checked INTEGER DEFAULT 0,"
                + "exercise_checked INTEGER DEFAULT 0,"
                + "sleep_checked INTEGER DEFAULT 0,"
                + "updated_at INTEGER,"
                + "UNIQUE(user_id, record_date),"
                + "FOREIGN KEY (user_id) REFERENCES " + TABLE_USERS + "(id)"
                + ")");
    }

    private void insertAllSolarTerms(SQLiteDatabase db) {
        insertTerm(db, 1, "立春", "Lìchūn",
                "https://img0.baidu.com/it/u=1452092233,3094228455&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=813",
                315, "2月3-5日",
                "立，始建也，春气始而建立也。立春是二十四节气之首，标志着春季的开始。",
                "气温回升，昼长夜短，乍暖还寒，万物复苏。东风解冻，蛰虫始振，鱼上冰。",
                "立春，为二十四节气之首。立，是\"开始\"之意；春，代表着温暖、生长。二十四节气最初是依据\"斗转星移\"制定，当北斗七星的斗柄指向寅位时为立春。立春标志着万物闭藏的冬季已过去，开始进入风和日暖、万物生长的春季。在自然界，立春最显著的特点就是万物开始有复苏的迹象。",
                "迎春：立春前一日，人们举行迎春仪式，迎接春神到来。\n咬春：吃春饼、春卷、萝卜等，寓意迎新纳吉。\n打春牛：用鞭子抽打泥塑春牛，象征春耕开始，祈求五谷丰登。",
                "宜食辛甘发散之品：韭菜、香菜、豆芽等助阳气生发。\n早睡早起：顺应春季阳气生发的特点，适当增加户外活动。\n注意保暖：\"春捂秋冻\"，初春气温变化大，不宜过早减衣。",
                "春", 1);

        insertTerm(db, 2, "雨水", "Yǔshuǐ",
                "https://img0.baidu.com/it/u=4110297279,667258469&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=692",
                330, "2月18-20日",
                "东风解冻，散而为雨。雨水节气意味着降雨开始增多，雨量渐增。",
                "气温回升较快，冰雪融化，降水增多。乍暖还寒，忽冷忽热，天气变化不定。",
                "雨水是二十四节气中的第二个节气。此时，气温回升、冰雪融化、降水增多，故取名为雨水。雨水节气时段一般从公历2月18日至20日开始，到3月4日或5日结束。雨水和谷雨、小雪、大雪一样，都是反映降水现象的节气。雨水节气后，北半球日照时数和强度都在增加，气温回升较快。",
                "回娘屋：出嫁的女儿带着礼物回娘家拜望父母。\n拉保保：四川地区在雨水节给孩子认干爹，祈求孩子平安成长。\n接寿：女婿给岳父母送节礼，祝愿长辈健康长寿。",
                "健脾祛湿：多食山药、薏米、红豆等健脾利湿食物。\n春捂防寒：雨水时节寒潮多发，不要过早脱去棉衣。\n调节情绪：春季肝气旺盛，保持心情愉悦，避免怒气伤肝。",
                "春", 2);

        insertTerm(db, 3, "惊蛰", "Jīngzhé",
                "https://img1.baidu.com/it/u=4081938170,3333147664&fm=253&fmt=auto&app=120&f=JPEG?w=1422&h=800",
                345, "3月5-7日",
                "春雷乍动，惊醒了蛰伏在土中冬眠的动物。惊蛰标志着仲春时节的开始。",
                "春雷始鸣，气温回升较快，雨水增多。桃花红，李花白，黄莺鸣叫，燕子归来。",
                "惊蛰，古称\"启蛰\"，是二十四节气中的第三个节气。惊蛰的意思是天气回暖，春雷始鸣，惊醒蛰伏于地下冬眠的昆虫。实际上，昆虫是听不到雷声的，大地回春、天气变暖才是它们结束冬眠的原因。惊蛰时节，中国大部分地区进入春耕季节。",
                "祭白虎：传说白虎是口舌是非之神，人们用纸糊的白虎祭祀，以求一年平安。\n打小人：用拖鞋拍打纸人，寓意驱赶霉运和小人。\n吃梨：惊蛰吃梨，寓意远离疾病，身体健康。",
                "养肝护肝：多吃菠菜、芹菜等绿色蔬菜清肝明目。\n预防感冒：惊蛰时节冷暖交替，注意预防呼吸道疾病。\n适度运动：散步、太极拳等柔和运动有助于阳气生发。",
                "春", 3);

        insertTerm(db, 4, "春分", "Chūnfēn",
                "https://img0.baidu.com/it/u=271036697,346710473&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1142",
                0, "3月20-22日",
                "春分者，阴阳相半也，故昼夜均而寒暑平。春分日太阳直射赤道，全球昼夜等长。",
                "气温继续回升，春雨增多，草长莺飞，百花争艳。昼夜温差较大，偶有倒春寒。",
                "春分是二十四节气中的第四个节气。春分的\"分\"有两个含义：一是\"季节平分\"，传统以立春到立夏之间为春季，而春分日正处于两个节气之中，正好平分了春季；二是\"昼夜平分\"，在春分这天，太阳直射赤道，昼夜等长，各为12小时。春分后，北半球昼渐长夜渐短。",
                "竖蛋：\"春分到，蛋儿俏\"，在春分日尝试把鸡蛋立起来。\n吃春菜：采食野苋菜（春碧蒿），祈求身体健康。\n送春牛：民间艺人制作春牛图送给各家各户，祝福丰收。",
                "阴阳平衡：饮食宜清淡，忌大热大寒，保持机体阴阳平衡。\n护肝养脾：多吃山药、红枣、枸杞等健脾养肝之品。\n适度春捂：春分时节昼夜温差大，注意适时增减衣物。",
                "春", 4);

        insertTerm(db, 5, "清明", "Qīngmíng",
                "https://img0.baidu.com/it/u=2967590217,3100091078&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=667",
                15, "4月4-6日",
                "万物生长此时，皆清洁而明净，故谓之清明。清明兼具自然节气与传统节日双重意义。",
                "气温升高，雨量增多，空气清新，阳光明媚。桃花初绽，杨柳泛青，处处明朗清净。",
                "清明是二十四节气中的第五个节气。清明时，气清景明，万物皆显，因此得名。清明既是二十四节气之一，也是中华民族的传统节日。清明节气在时间和天气物候特点上为清明节俗的形成提供了重要条件。清明节有扫墓祭祖、踏青春游等传统习俗。",
                "扫墓祭祖：祭奠祖先，缅怀先人，是清明节最核心的传统。\n踏青郊游：清明时节春光明媚，人们结伴出游，欣赏春光。\n放风筝：清明放风筝是一项广受欢迎的活动，寓意放走霉运。",
                "养肝明目：多食荠菜、菠菜、菊花茶等清肝明目食材。\n预防过敏：清明花粉多，过敏体质需注意防护。\n适度运动：踏青散步是最佳春季运动，舒展筋骨，畅达心情。",
                "春", 5);

        insertTerm(db, 6, "谷雨", "Gǔyǔ",
                "https://img2.baidu.com/it/u=2253373647,1494040220&fm=253&fmt=auto&app=120&f=JPEG?w=1422&h=800",
                30, "4月19-21日",
                "雨生百谷。谷雨是春季最后一个节气，降雨充足而及时，谷类作物茁壮成长。",
                "气温升高加快，降雨明显增多，空气湿度大。柳絮飞落，杜鹃夜啼，牡丹吐蕊。",
                "谷雨是二十四节气中的第六个节气，也是春季的最后一个节气。谷雨取自\"雨生百谷\"之意，此时降水明显增加，田中的秧苗初插、作物新种，最需要雨水的滋润。降雨量充足而及时，谷类作物能茁壮成长。谷雨与雨水、小雪、大雪等节气一样，都是反映降水现象的节气。",
                "喝谷雨茶：谷雨这天采的茶（雨前茶）清火明目，品质极佳。\n赏牡丹：谷雨时节正是牡丹盛开的季节，民间有\"谷雨三朝看牡丹\"之说。\n食香椿：谷雨前香椿嫩如丝，民间有\"雨前香椿嫩如丝\"的说法。",
                "健脾祛湿：谷雨雨水多，湿气重，多食薏米、赤小豆、山药健脾祛湿。\n防湿防潮：注意居室通风，衣物保持干燥。\n养肝健脾：适当进食酸味食物，收敛肝气，补益脾胃。",
                "春", 6);

        insertTerm(db, 7, "立夏", "Lìxià",
                "https://img0.baidu.com/it/u=429239272,1417740255&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=773",
                45, "5月5-7日",
                "立，建始也；夏，假也，物至此时皆假大也。立夏标志着夏季的开始。",
                "气温显著升高，雷雨增多，植物进入旺盛生长期。蝼蝈鸣，蚯蚓出，王瓜生。",
                "立夏是二十四节气中的第七个节气，也是夏季的第一个节气。立夏表示告别春天，是夏天的开始。春生、夏长、秋收、冬藏，时至立夏，万物繁茂。由于中国幅员辽阔，南北跨度大，各地自然节律不一。立夏时节，中国只有福州到南岭一线以南地区进入夏季。",
                "迎夏：古代帝王率百官到南郊迎夏，举行祭祀仪式。\n称人：立夏称体重，寓意不怕夏季炎热，健康平安。\n吃立夏蛋：煮鸡蛋用彩线编织成蛋套挂在孩子胸前，祈求平安。",
                "养心安神：夏季对应心脏，多食红色食物如红枣、红豆、番茄养心。\n午休养神：立夏后昼长夜短，适当午睡补充精力。\n清淡饮食：减少油腻，多食蔬果，适当补充苦味食物清心泄火。",
                "夏", 7);

        insertTerm(db, 8, "小满", "Xiǎomǎn",
                "https://img0.baidu.com/it/u=102606734,3061650019&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1069",
                60, "5月20-22日",
                "物致于此小得盈满。小满时夏熟作物的籽粒开始灌浆饱满，但还未成熟。",
                "气温升高，降雨增多，空气潮湿闷热。麦类灌浆乳熟，蚕茧结成，石榴花红。",
                "小满是二十四节气中的第八个节气，也是夏季的第二个节气。小满之名，有两层含义：第一，与气候降水有关，小满节气期间南方的暴雨开始增多，降水频繁，民谚云\"小满小满，江河渐满\"；第二，与农业小麦有关，在北方地区小满节气期间降雨较少甚至无雨，这个\"满\"是指小麦的饱满程度。",
                "祭蚕神：小满时节蚕茧结成，蚕农祭祀蚕神感谢庇佑。\n吃苦菜：小满前后青黄不接，苦菜是旧时的重要食物来源。\n抢水：小满时节降雨不足时要引水灌溉农田。",
                "清热祛湿：多食苦瓜、冬瓜、绿豆等清热解暑利湿之品。\n预防皮肤病：天气闷热潮湿，注意皮肤清洁，预防湿疹。\n适度出汗：运动不宜过度，以微微出汗为宜，忌大汗伤津。",
                "夏", 8);

        insertTerm(db, 9, "芒种", "Mángzhòng",
                "https://img1.baidu.com/it/u=2002928246,1676730380&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=913",
                75, "6月5-7日",
                "有芒之谷可稼种矣。芒种意味着小麦等有芒作物成熟，也是晚稻等播种时节。",
                "气温高，雨量充沛，空气湿度大，进入典型夏季气候。螳螂生，鹏始鸣，反舌无声。",
                "芒种是二十四节气中的第九个节气，夏季的第三个节气。芒种，是\"有芒之谷类作物可种\"的意思。这个时节气温显著升高、雨量充沛、空气湿度大，适宜晚稻等谷类作物种植。农事耕种以\"芒种\"这节气为界，过此之后种植成活率就越来越低。民谚\"芒种不种，再种无用\"讲的就是这个道理。",
                "送花神：芒种已近五月间，百花开始凋残，民间举行仪式饯送花神。\n煮青梅：芒种时梅子成熟，煮青梅酒食用，消暑解渴。\n安苗：安徽地区在芒种时举行安苗祭祀，祈求丰收。",
                "清热解暑：多食西瓜、黄瓜、绿豆汤等清热解暑食物。\n午休养心：11点至13点心经当令，适当午休养心。\n注意防暑：芒种后天气炎热，避免长时间户外暴晒。",
                "夏", 9);

        insertTerm(db, 10, "夏至", "Xiàzhì",
                "https://img0.baidu.com/it/u=1111199334,1704484673&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1097",
                90, "6月21-22日",
                "日北至，日长之至，日影短至，故曰夏至。夏至是北半球白昼最长的一天。",
                "气温高，湿度大，雷阵雨频繁，偶有伏旱。鹿角解，蝉始鸣，半夏生。",
                "夏至是二十四节气中的第十个节气，夏季的第四个节气。夏至这天，太阳直射地面的位置到达一年的最北端，几乎直射北回归线，此时北半球各地的白昼时间达到全年最长。对于北回归线及其以北的地区来说，夏至也是一年中正午太阳高度最高的一天。",
                "祭地祀祖：夏至时值麦收，自古有庆祝丰收、祭祀祖先之俗。\n吃夏至面：\"冬至饺子夏至面\"，夏至吃面是重要食俗。\n互赠扇子：夏至天气炎热，互相赠送扇子表示关心。",
                "养心清火：夏至心火旺，多食苦瓜、莲子心等清心降火之物。\n午休养阳：夏至一阴生，注意保护初生的阴气，适当午休。\n忌贪凉：避免过度冷饮冷食，防止损伤脾胃阳气。",
                "夏", 10);

        insertTerm(db, 11, "小暑", "Xiǎoshǔ",
                "https://img2.baidu.com/it/u=4213475999,3841768658&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                105, "7月6-8日",
                "暑，热也，小暑为小热，意指天气开始炎热，但还没到最热。",
                "天气炎热，雷暴频繁，雨量集中，进入伏天。温风至，蟋蟀居宇，鹰始鸷。",
                "小暑是二十四节气中的第十一个节气，夏季的第五个节气。暑，是炎热的意思，小暑为小热，还不十分热。小暑虽不是一年中最炎热的时节，但紧接着就是一年中最热的节气大暑，民间有\"小暑大暑，上蒸下煮\"之说。中国多地自小暑起进入雷暴最多的时节。",
                "晒书画衣物：小暑时节阳光强烈，民间有晒书画、衣物的习俗防霉防蛀。\n尝新米：小暑前后新米上市，农村有\"食新\"的习俗。\n吃暑羊：江苏等地在小暑时吃羊肉，以热制热。",
                "防暑降温：多饮温开水、淡盐水，防止中暑脱水。\n健脾祛湿：伏天湿气重，多食红豆、薏仁、茯苓健脾利湿。\n冬病夏治：三伏天是贴三伏贴的最佳时机，可预防冬季疾病。",
                "夏", 11);

        insertTerm(db, 12, "大暑", "Dàshǔ",
                "https://img0.baidu.com/it/u=2196490180,2378791325&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=1082",
                120, "7月22-24日",
                "暑，热也，大暑乃炎热之极也。大暑是一年中最热的节气。",
                "高温酷热，雷暴台风频繁，是一年中最热的时期。腐草为萤，土润溽暑，大雨时行。",
                "大暑是二十四节气中的第十二个节气，夏季的最后一个节气。大暑相对小暑，更加炎热，是一年中阳光最猛烈、最炎热的节气，\"湿热交蒸\"在此时到达顶点。大暑节气正值\"三伏天\"里的\"中伏\"前后，是一年中最热的时段。此时中国除青藏高原及东北北部外，大部分地区天气炎热。",
                "饮伏茶：大暑喝伏茶解暑，由金银花、夏枯草等十多味中草药煮成。\n烧伏香：民间大暑时烧香祈福，祈求风调雨顺，百谷丰登。\n吃仙草：广东等地大暑吃仙草（凉粉），消暑解毒。",
                "防暑降温：避免正午外出，多喝绿豆汤、酸梅汤消暑解渴。\n补水生津：高温大汗易伤津液，及时补充水分和电解质。\n清补为主：大暑饮食以清淡滋补为宜，如鸭肉、冬瓜、薏米。",
                "夏", 12);

        insertTerm(db, 13, "立秋", "Lìqiū",
                "https://img2.baidu.com/it/u=1034771290,977352347&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                135, "8月7-9日",
                "秋，揪也，物于此而揪敛也。立秋标志着秋季的开始。",
                "天气由热转凉，早晚温差增大，降雨减少。凉风至，白露降，寒蝉鸣。",
                "立秋是二十四节气中的第十三个节气，秋季的第一个节气。立秋是阳气渐收、阴气渐长，由阳盛逐渐转变为阴盛的节点。立秋意味着降水、湿度等处于一年中的转折点，趋于下降或减少。在自然界，万物开始从繁茂成长趋向萧索成熟。但立秋并不代表酷热天气就此结束，立秋还处在暑热时段。",
                "贴秋膘：立秋称体重，比立夏轻了就要\"贴秋膘\"，吃炖肉补身体。\n啃秋：立秋日吃西瓜或甜瓜，寓意炎夏结束，秋天来临。\n晒秋：山区居民利用房前屋后晾晒农作物，形成美丽的晒秋景观。",
                "养肺润燥：秋燥易伤肺，多食梨、百合、银耳滋阴润肺。\n早卧早起：顺应秋季收敛之气，早睡早起。\n少辛增酸：减少辛辣，多食酸味食物如苹果、葡萄收敛肺气。",
                "秋", 13);

        insertTerm(db, 14, "处暑", "Chǔshǔ",
                "https://img2.baidu.com/it/u=2046039754,928945700&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=889",
                150, "8月22-24日",
                "处，止也，暑气至此而止矣。处暑表示暑热天气到此结束。",
                "气温下降明显，昼夜温差加大，秋高气爽。鹰乃祭鸟，天地始肃，禾乃登。",
                "处暑是二十四节气中的第十四个节气，秋季的第二个节气。\"处\"是终止、躲藏的意思，处暑即\"出暑\"，是炎热离开的意思。处暑意味着酷热难熬的天气到了尾声，这期间天气虽仍热，但已是呈下降趋势。处暑节气后，中国大部分地区雨季将结束，降水量减少。",
                "祭祖迎秋：处暑前后民间有祭祀祖先的习俗，迎接秋天的到来。\n放河灯：处暑时节放河灯（荷花灯），寄托对逝去亲人的思念。\n开渔节：处暑后是渔业收获时节，沿海地区举办开渔节庆祝。",
                "防秋燥：多饮水，食用梨、蜂蜜、银耳等润肺生津食物。\n调整作息：早睡早起，适当午休，适应秋天气候变化。\n适度运动：秋高气爽适合户外运动，但避免大量出汗。",
                "秋", 14);

        insertTerm(db, 15, "白露", "Báilù",
                "https://img1.baidu.com/it/u=408668057,3210074862&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=1083",
                165, "9月7-9日",
                "阴气渐重，露凝而白也。白露时节昼夜温差大，清晨草木上凝结白色露珠。",
                "气温下降加快，昼夜温差悬殊，秋燥明显。鸿雁来，玄鸟归，群鸟养羞。",
                "白露是二十四节气中的第十五个节气，秋季的第三个节气。白露是反映自然界寒气增长的重要节气。由于天气逐渐转凉，白昼有阳光尚热，但傍晚后气温便很快下降，昼夜温差大。白露基本结束了暑天的闷热，天气渐渐转凉，寒生露凝。古人以四时配五行，秋属金，金色白，以白形容秋露，故名\"白露\"。",
                "祭禹王：太湖地区在白露时节祭祀大禹，祈求风调雨顺。\n喝白露茶：白露时节采摘的茶叶品质优良，味道醇厚。\n吃龙眼：福州等地白露吃龙眼，认为此时龙眼最补身体。",
                "防秋燥：多食百合、莲子、梨等润肺养阴之品。\n添衣保暖：\"白露身不露\"，气温下降要及时添加衣物。\n护肺养肺：秋燥伤肺，可做深呼吸和扩胸运动养护肺气。",
                "秋", 15);

        insertTerm(db, 16, "秋分", "Qiūfēn",
                "https://img1.baidu.com/it/u=1571356399,1276611718&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=668",
                180, "9月22-24日",
                "秋分者，阴阳相半也，故昼夜均而寒暑平。秋分日太阳直射赤道，全球昼夜等长。",
                "气温下降，秋高气爽，天高云淡。雷始收声，蛰虫坯户，水始涸。",
                "秋分是二十四节气中的第十六个节气，秋季的第四个节气。秋分这天太阳几乎直射地球赤道，全球各地昼夜等长。秋分日后，太阳光直射位置南移，北半球昼短夜长，昼夜温差加大，气温逐日下降。秋分曾是传统的\"祭月节\"，后来演变为中秋节。",
                "祭月：秋分曾是传统的祭月节，后来才调至中秋。\n竖蛋：\"秋分到，蛋儿俏\"，与春分一样有竖蛋的习俗。\n吃秋菜：岭南地区秋分吃秋菜（野苋菜），祈求身体健康。",
                "滋阴润肺：秋分干燥，多食蜂蜜、芝麻、核桃滋阴润燥。\n调节情绪：秋季草木凋零易生悲秋情绪，保持乐观心态。\n防寒保暖：秋分后寒凉渐重，注意腹部和关节保暖。",
                "秋", 16);

        insertTerm(db, 17, "寒露", "Hánlù",
                "https://img0.baidu.com/it/u=2053933637,4093761172&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=664",
                195, "10月7-9日",
                "露气寒冷，将凝结也。寒露时气温比白露更低，露水更冷，即将结冰。",
                "气温持续下降，寒意渐浓，秋燥明显。鸿雁来宾，雀入大水为蛤，菊有黄华。",
                "寒露是二十四节气中的第十七个节气，秋季的第五个节气。寒露是一个反映气候变化特征的节气。进入寒露，时有冷空气南下，昼夜温差较大，并且秋燥明显。寒露以后，北方冷空气已有一定势力，中国大部分地区在冷高压控制之下，雨季结束。",
                "登高赏菊：寒露时节菊花盛开，人们登高赏菊饮酒。\n吃芝麻：寒露吃芝麻，润燥养肺，预防秋燥。\n秋钓：寒露时节水温下降，鱼儿向深水区游动，正是秋钓好时节。",
                "防寒保暖：\"白露身不露，寒露脚不露\"，注意足部保暖。\n润肺养阴：多食梨、蜂蜜、银耳、百合等滋润食物。\n预防感冒：寒露气温骤降，注意添衣，预防呼吸道疾病。",
                "秋", 17);

        insertTerm(db, 18, "霜降", "Shuāngjiàng",
                "https://img2.baidu.com/it/u=3750489053,3309873333&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1037",
                210, "10月23-24日",
                "气肃而凝，露结为霜矣。霜降是秋季最后一个节气，天气渐冷，开始有霜。",
                "气温骤降，秋燥更加明显，昼夜温差大。豺乃祭兽，草木黄落，蛰虫咸俯。",
                "霜降是二十四节气中的第十八个节气，秋季的最后一个节气。进入霜降节气后，深秋景象明显，冷空气南下越来越频繁。霜降不是表示\"降霜\"，而是表示气温骤降、昼夜温差大。就全国平均而言，\"霜降\"是一年之中昼夜温差最大的时节。霜降节气后，深秋景象明显，冷空气南下越来越频繁。",
                "吃柿子：霜降吃柿子，润肺止咳，有\"霜降吃丁柿，不会流鼻涕\"之说。\n赏红叶：霜降后枫叶变红，是观赏红叶的最佳时节。\n进补：民间有\"补冬不如补霜降\"的说法，霜降是进补的好时机。",
                "润肺养阴：多食梨、甘蔗、白萝卜、柿子等润肺生津食物。\n保暖防寒：注意膝关节和腹部保暖，预防老寒腿。\n适度进补：适当食用牛肉、羊肉等温补食物，为过冬储备能量。",
                "秋", 18);

        insertTerm(db, 19, "立冬", "Lìdōng",
                "https://img1.baidu.com/it/u=3953464198,4195617012&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=750",
                225, "11月7-8日",
                "冬，终也，万物收藏也。立冬标志着冬季的开始，万物进入休养收藏状态。",
                "气温骤降，北方开始降雪，南方秋意渐浓。水始冰，地始冻，雉入大水为蜃。",
                "立冬是二十四节气中的第十九个节气，冬季的第一个节气。立冬表示自此进入了冬季，意味着风雨、干湿、光照、气温等处于转折点上，开始从秋季向冬季气候过渡。立冬在古代社会是\"四时八节\"之一，是非常重要的节日，在中国部分地区有祭祖、饮宴等习俗。",
                "吃饺子：北方立冬吃饺子，\"立冬不端饺子碗，冻掉耳朵没人管\"。\n冬泳：立冬之日，冬泳爱好者以冬泳方式迎接冬天的到来。\n补冬：立冬是进补的最佳时节，以抵御即将到来的寒冬。",
                "温补肾阳：多食核桃、羊肉、黑芝麻等温补肾阳之品。\n早卧晚起：顺应冬季闭藏之气，早睡晚起，待日出后再活动。\n防寒保暖：注意头部、颈部、背部保暖，预防寒邪入侵。",
                "冬", 19);

        insertTerm(db, 20, "小雪", "Xiǎoxuě",
                "https://img1.baidu.com/it/u=1976202111,3760472663&fm=253&fmt=auto&app=120&f=JPEG?w=668&h=500",
                240, "11月22-23日",
                "十月中，雨下而为寒气所薄，故凝而为雪。小雪表示开始降雪，但雪量不大。",
                "气温持续走低，北方开始降雪，南方阴雨增多。虹藏不见，天气上升，闭塞而成冬。",
                "小雪是二十四节气中的第二十个节气，冬季的第二个节气。小雪是反映降水与气温的节气，它是寒潮和强冷空气活动频数较高的节气。小雪的到来，意味着天气会越来越冷、降水量渐增。\"雪\"是寒冷天气的产物，小雪节气的到来意味着寒意越来越明显。",
                "腌腊肉：小雪后气温干燥，是腌制腊肉香肠的好时机。\n吃糍粑：南方地区小雪吃糍粑（糯米制成的食品），软糯香甜。\n晒鱼干：沿海地区在小雪时节晾晒鱼干，储备冬粮。",
                "温补阳气：多食羊肉、牛肉、核桃等温补食物御寒。\n防抑郁：冬季日照减少易导致情绪低落，保持户外活动和社交。\n泡脚暖身：每晚热水泡脚促进血液循环，有助睡眠。",
                "冬", 20);

        insertTerm(db, 21, "大雪", "Dàxuě",
                "https://img2.baidu.com/it/u=3215504867,3994987217&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=750",
                255, "12月6-8日",
                "大者，盛也，至此而雪盛矣。大雪时节降雪量增大，范围更广。",
                "气温显著下降，降雪量增多，北方冰天雪地。鹖鴠不鸣，虎始交，荔挺出。",
                "大雪是二十四节气中的第二十一个节气，冬季的第三个节气。大雪节气是一个气候概念，它代表的是大雪节气期间的气候特征，即气温与降水量。大雪节气与小雪节气一样，都是反映气温与降水变化趋势的节气，它是古代农耕文化对于节令的反映。大雪节气的特点是气温显著下降、降水量增多。",
                "腌肉：大雪时节腌制越冬食品，有\"小雪腌菜，大雪腌肉\"之说。\n观冰雕：北方大雪后冰雕雪塑成为特色景观。\n吃红枣糕：红枣糕香甜软糯，补气养血，适合冬季食用。",
                "温补肾阳：多食黑豆、黑芝麻、羊肉等温补肾阳食物。\n预防心脑血管疾病：寒冷天气血管收缩，注意保暖防寒。\n适度运动：冬季运动不宜过度，太极拳、八段锦等柔和运动最佳。",
                "冬", 21);

        insertTerm(db, 22, "冬至", "Dōngzhì",
                "https://img0.baidu.com/it/u=3199527161,2778735477&fm=253&fmt=auto&app=120&f=JPEG?w=1098&h=800",
                270, "12月21-23日",
                "阴极之至，阳气始生。冬至是北半球白昼最短的一天，也是阳气回升的起点。",
                "气温极低，天寒地冻，昼短夜长到极致。蚯蚓结，麋角解，水泉动。",
                "冬至是二十四节气中的第二十二个节气，冬季的第四个节气。冬至是北半球各地白昼最短、黑夜最长的一天。冬至也是太阳直射点北返的转折点，这天过后它将走\"回头路\"，北半球白昼将会逐日增长。冬至兼具自然与人文两大内涵，既是二十四节气中一个重要节气，也是中国民间的传统祭祖节日。",
                "吃饺子：北方冬至吃饺子，\"冬至不端饺子碗，冻掉耳朵没人管\"。\n吃汤圆：南方冬至吃汤圆，\"吃了汤圆大一岁\"，寓意团圆。\n祭天祭祖：冬至是重要的祭祀日子，祭拜天地祖先。",
                "温补阳气：冬至一阳生，适当进补羊肉、枸杞、桂圆等温阳食物。\n早卧晚起：冬至夜最长，宜早睡晚起，养精蓄锐。\n艾灸保健：冬至艾灸关元、足三里等穴位，温补阳气。",
                "冬", 22);

        insertTerm(db, 23, "小寒", "Xiǎohán",
                "https://img1.baidu.com/it/u=2870191096,1460006905&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=1083",
                285, "1月5-7日",
                "寒，冷也，小寒为寒气未极。小寒是一年中开始进入最寒冷时段的节气。",
                "天寒地冻，滴水成冰，北风凛冽。雁北乡，鹊始巢，雉始鸲。",
                "小寒是二十四节气中的第二十三个节气，冬季的第五个节气。小寒是天气寒冷但还没有到极点的意思。小寒时节，太阳直射点还在南半球，北半球的热量还处于散失的状态，白天吸收的热量还是少于夜晚释放的热量，因此北半球的气温还在持续降低。在中国大部分地区，小寒是一年中最冷的节气。",
                "吃腊八粥：小寒临近腊八节，喝腊八粥暖身驱寒。\n探梅：小寒时节梅花初放，人们踏雪寻梅，别有一番情趣。\n冰戏：北方小寒时节河面冰层坚实，人们进行滑冰等冰上活动。",
                "温补御寒：多食羊肉、生姜、桂圆等温热食物驱寒暖身。\n防寒防冻：出门注意保暖，尤其保护好头、手、脚。\n适度运动：冬季运动不宜过早，太阳出来后再进行锻炼。",
                "冬", 23);

        insertTerm(db, 24, "大寒", "Dàhán",
                "https://img1.baidu.com/it/u=3862852947,4118464189&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=667",
                300, "1月20-21日",
                "寒气之逆极，故谓大寒。大寒是一年中最后一个节气，也是寒气最盛的时节。",
                "全年最冷时期，冰天雪地，寒风刺骨。鸡始乳，征鸟厉疾，水泽腹坚。",
                "大寒是二十四节气中的第二十四个节气，冬季的第六个节气。大寒同小寒一样，也是表示天气寒冷程度的节气，大寒是天气寒冷到极致的意思。大寒节气处在三九、四九时段，此时寒潮南下频繁，是一年中的最寒冷时节。大寒一过，又开始新的一个轮回，正所谓冬去春来。",
                "尾牙祭：农历十二月十六日为尾牙，商家祭拜土地公，宴请员工。\n除尘：大寒至立春期间\"除尘\"大扫除，准备迎接新年。\n备年货：大寒时节开始置办年货，准备过年。",
                "温补防寒：大寒时节最冷，多食温补食物如当归生姜羊肉汤。\n预防冻伤：严寒天气注意保暖，尤其手指脚趾等末梢部位。\n养精蓄锐：大寒后即将立春，注意调养身体迎接春季。",
                "冬", 24);
    }

    private void insertTerm(SQLiteDatabase db, int id, String name, String pinyin, String imageUrl,
                            int solarLongitude, String gregorianDate, String meaning,
                            String climateFeatures, String description, String customs,
                            String healthTips, String season, int sortOrder) {
        ContentValues cv = new ContentValues();
        cv.put("id", id);
        cv.put("name", name);
        cv.put("pinyin", pinyin);
        cv.put("image_url", imageUrl);
        cv.put("solar_longitude", solarLongitude);
        cv.put("gregorian_date", gregorianDate);
        cv.put("meaning", meaning);
        cv.put("climate_features", climateFeatures);
        cv.put("description", description);
        cv.put("customs", customs);
        cv.put("health_tips", healthTips);
        cv.put("season", season);
        cv.put("sort_order", sortOrder);
        db.insert(TABLE_SOLAR_TERMS, null, cv);
    }

    // ==================== 用户相关操作 ====================

    public long registerUser(String username, String password) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("password", password);
        cv.put("created_at", System.currentTimeMillis());
        long result = db.insert(TABLE_USERS, null, cv);
        db.close();
        return result;
    }

    public User loginUser(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                "username=? AND password=?", new String[]{username, password},
                null, null, null);
        User user = null;
        if (cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow("username")));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow("password")));
            user.setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")));
        }
        cursor.close();
        db.close();
        return user;
    }

    public boolean isUsernameExists(String username) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                "username=?", new String[]{username}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public boolean updatePassword(int userId, String oldPassword, String newPassword) {
        SQLiteDatabase db = getWritableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                "id=? AND password=?", new String[]{String.valueOf(userId), oldPassword},
                null, null, null);
        if (cursor.getCount() == 0) {
            cursor.close();
            db.close();
            return false;
        }
        cursor.close();
        ContentValues cv = new ContentValues();
        cv.put("password", newPassword);
        int rows = db.update(TABLE_USERS, cv, "id=?", new String[]{String.valueOf(userId)});
        db.close();
        return rows > 0;
    }

    // ==================== 节气相关操作 ====================

    public List<SolarTerm> getAllSolarTerms() {
        List<SolarTerm> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_SOLAR_TERMS, null, null, null, null, null, "sort_order ASC");
        while (cursor.moveToNext()) {
            list.add(cursorToTerm(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public List<SolarTerm> getSolarTermsBySeason(String season) {
        List<SolarTerm> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_SOLAR_TERMS, null,
                "season=?", new String[]{season}, null, null, "sort_order ASC");
        while (cursor.moveToNext()) {
            list.add(cursorToTerm(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public List<SolarTerm> searchSolarTerms(String keyword) {
        List<SolarTerm> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_SOLAR_TERMS, null,
                "name LIKE ? OR description LIKE ? OR customs LIKE ?",
                new String[]{"%" + keyword + "%", "%" + keyword + "%", "%" + keyword + "%"},
                null, null, "sort_order ASC");
        while (cursor.moveToNext()) {
            list.add(cursorToTerm(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public SolarTerm getSolarTermById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_SOLAR_TERMS, null,
                "id=?", new String[]{String.valueOf(id)}, null, null, null);
        SolarTerm term = null;
        if (cursor.moveToFirst()) {
            term = cursorToTerm(cursor);
        }
        cursor.close();
        db.close();
        return term;
    }

    // ==================== 收藏相关操作 ====================

    public boolean addFavorite(int userId, int termId) {
        SQLiteDatabase db = getWritableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, null,
                "user_id=? AND term_id=?", new String[]{String.valueOf(userId), String.valueOf(termId)},
                null, null, null);
        if (cursor.getCount() > 0) {
            cursor.close();
            db.close();
            return false;
        }
        cursor.close();
        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("term_id", termId);
        cv.put("created_at", System.currentTimeMillis());
        long result = db.insert(TABLE_FAVORITES, null, cv);
        db.close();
        return result != -1;
    }

    public boolean removeFavorite(int userId, int termId) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_FAVORITES, "user_id=? AND term_id=?",
                new String[]{String.valueOf(userId), String.valueOf(termId)});
        db.close();
        return rows > 0;
    }

    public boolean isFavorite(int userId, int termId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_FAVORITES, null,
                "user_id=? AND term_id=?", new String[]{String.valueOf(userId), String.valueOf(termId)},
                null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public List<SolarTerm> getFavoritesByUser(int userId) {
        List<SolarTerm> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String sql = "SELECT s.* FROM " + TABLE_SOLAR_TERMS + " s "
                + "INNER JOIN " + TABLE_FAVORITES + " f ON s.id = f.term_id "
                + "WHERE f.user_id = ? ORDER BY f.created_at DESC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(userId)});
        while (cursor.moveToNext()) {
            SolarTerm term = cursorToTerm(cursor);
            term.setFavorite(true);
            list.add(term);
        }
        cursor.close();
        db.close();
        return list;
    }

    private SolarTerm cursorToTerm(Cursor cursor) {
        SolarTerm term = new SolarTerm();
        term.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        term.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
        term.setPinyin(cursor.getString(cursor.getColumnIndexOrThrow("pinyin")));
        term.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow("image_url")));
        term.setSolarLongitude(cursor.getInt(cursor.getColumnIndexOrThrow("solar_longitude")));
        term.setGregorianDate(cursor.getString(cursor.getColumnIndexOrThrow("gregorian_date")));
        term.setMeaning(cursor.getString(cursor.getColumnIndexOrThrow("meaning")));
        term.setClimateFeatures(cursor.getString(cursor.getColumnIndexOrThrow("climate_features")));
        term.setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")));
        term.setCustoms(cursor.getString(cursor.getColumnIndexOrThrow("customs")));
        term.setHealthTips(cursor.getString(cursor.getColumnIndexOrThrow("health_tips")));
        term.setSeason(cursor.getString(cursor.getColumnIndexOrThrow("season")));
        term.setSortOrder(cursor.getInt(cursor.getColumnIndexOrThrow("sort_order")));
        return term;
    }

    // ==================== 食谱相关操作 ====================

    private void insertAllRecipes(SQLiteDatabase db) {
        insertRecipe(db, 1, "春饼", 1, "立春",
                "https://img2.baidu.com/it/u=1232256933,1202131087&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "立春时节，北方有\"咬春\"习俗，吃春饼寓意迎新纳吉、五谷丰登。",
                "面粉、韭菜、豆芽、鸡蛋、甜面酱",
                "1. 和面擀成薄饼，平底锅烙至两面微黄。\n2. 韭菜、豆芽分别炒熟。\n3. 摊鸡蛋切丝。\n4. 春饼卷菜同食，蘸甜面酱。",
                "春", 1);

        insertRecipe(db, 2, "雨水茶", 2, "雨水",
                "https://img0.baidu.com/it/u=2639228783,478355834&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "雨水前后，江南新茶初采，品一杯明前茶，感受春气萌发。",
                "明前绿茶、山泉水",
                "1. 温杯洁具，以85℃左右热水冲泡。\n2. 投茶3克，注水150毫升。\n3. 静置1分钟后品饮，可续水2-3次。",
                "春", 2);

        insertRecipe(db, 3, "惊蛰梨", 3, "惊蛰",
                "https://img1.baidu.com/it/u=3120717760,4131865457&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1050",
                "民间有\"惊蛰吃梨\"的习俗，寓意远离疾病，润喉清肺。",
                "雪梨、冰糖、枸杞",
                "1. 雪梨洗净去核切块。\n2. 加冰糖与适量水，小火炖20分钟。\n3. 出锅前撒枸杞即可。",
                "春", 3);

        insertRecipe(db, 4, "春菜羹", 4, "春分",
                "https://img0.baidu.com/it/u=4163526442,3577934389&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=859",
                "春分食春菜，采野苋菜做羹，祈求一年身康体健。",
                "野苋菜、豆腐、姜丝、盐",
                "1. 春菜洗净焯水切段。\n2. 豆腐切小块。\n3. 水沸后下豆腐与春菜，加姜丝煮5分钟。\n4. 加盐调味即可。",
                "春", 4);

        insertRecipe(db, 5, "清明青团", 5, "清明",
                "https://img2.baidu.com/it/u=2307563032,2604796375&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=666",
                "江南清明必食青团，以艾草汁和糯米粉制成，寄托思念之情。",
                "糯米粉、艾草汁、豆沙馅、猪油",
                "1. 糯米粉加艾草汁和成面团。\n2. 包入豆沙馅，搓圆。\n3. 蒸笼大火蒸15分钟即可。",
                "春", 5);

        insertRecipe(db, 6, "谷雨茶", 6, "谷雨",
                "https://img1.baidu.com/it/u=155109547,1438288579&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1050",
                "谷雨采茶正当时，此时所制春茶香气浓郁，有\"雨前茶\"之称。",
                "谷雨新茶、泉水",
                "1. 茶具以沸水烫洗。\n2. 取3克茶叶，90℃水冲泡。\n3. 第一泡30秒出汤，滋味鲜爽。",
                "春", 6);

        insertRecipe(db, 7, "立夏蛋", 7, "立夏",
                "https://img1.baidu.com/it/u=3994588172,86302085&fm=253&fmt=auto&app=120&f=JPEG?w=889&h=500",
                "立夏吃蛋，小孩挂蛋斗，寓意夏日平安、身体强壮。",
                "鸡蛋、茶叶、八角、酱油",
                "1. 鸡蛋煮熟后敲裂外壳。\n2. 加入茶叶、八角、酱油卤制30分钟。\n3. 浸泡过夜更入味。",
                "夏", 7);

        insertRecipe(db, 8, "小满苦菜", 8, "小满",
                "https://img1.baidu.com/it/u=2014300716,3089901315&fm=253&fmt=auto&app=120&f=JPEG?w=1025&h=800",
                "小满时节食苦菜，顺应夏初阳气，清热解暑。",
                "苦菜、蒜瓣、香油、醋",
                "1. 苦菜洗净焯水去苦。\n2. 挤干水分切段。\n3. 加蒜末、香油、醋拌匀。",
                "夏", 8);

        insertRecipe(db, 9, "芒种青梅", 9, "芒种",
                "https://img0.baidu.com/it/u=2692249637,1376878188&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=657",
                "芒种前后青梅成熟，可泡制青梅酒或做青梅酱，消夏解腻。",
                "青梅、冰糖、白酒",
                "1. 青梅洗净晾干，去蒂。\n2. 与冰糖交替装入密封罐。\n3. 倒入白酒，密封浸泡3个月。",
                "夏", 9);

        insertRecipe(db, 10, "夏至面", 10, "夏至",
                "https://img2.baidu.com/it/u=3454946372,392976598&fm=253&fmt=auto&app=138&f=JPEG?w=1199&h=800",
                "\"冬至饺子夏至面\"，夏至吃面寓意顺时纳福、消暑开胃。",
                "手擀面、黄瓜丝、芝麻酱、蒜水",
                "1. 面条煮熟过凉水。\n2. 黄瓜切丝，调芝麻酱与蒜水。\n3. 面条拌料即可食。",
                "夏", 10);

        insertRecipe(db, 11, "小暑绿豆汤", 11, "小暑",
                "https://img0.baidu.com/it/u=3629395891,636805537&fm=253&fmt=auto&app=120&f=JPEG?w=1072&h=800",
                "小暑炎热，一碗冰镇绿豆汤是民间最经典的消暑饮品。",
                "绿豆、冰糖、清水",
                "1. 绿豆浸泡2小时后加水煮。\n2. 大火煮沸转小火，煮至开花。\n3. 加冰糖，冷藏后饮用。",
                "夏", 11);

        insertRecipe(db, 12, "大暑仙草", 12, "大暑",
                "https://img2.baidu.com/it/u=1516186539,4202981644&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "闽南大暑食仙草，清凉降火，是盛夏消暑的传统甜品。",
                "仙草粉、清水、蜂蜜、水果",
                "1. 仙草粉加水搅匀，加热至凝固。\n2. 冷却后切小块。\n3. 加蜂蜜、水果同食。",
                "夏", 12);

        insertRecipe(db, 13, "立秋贴秋膘", 13, "立秋",
                "https://img0.baidu.com/it/u=1917223472,3483449843&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=667",
                "立秋\"贴秋膘\"，炖肉进补，弥补夏日消耗，迎接秋凉。",
                "五花肉、土豆、八角、生抽",
                "1. 五花肉切块焯水。\n2. 炒糖色后下肉块翻炒。\n3. 加土豆、调料炖40分钟至软烂。",
                "秋", 13);

        insertRecipe(db, 14, "处暑鸭子", 14, "处暑",
                "https://img0.baidu.com/it/u=780304705,3195724293&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "处暑送暑，江浙一带有处暑吃鸭的习俗，滋阴润燥。",
                "鸭子、姜葱、料酒、酱油",
                "1. 鸭子切块焯水。\n2. 姜葱爆香，下鸭块翻炒。\n3. 加料酒、酱油与水，焖煮35分钟。",
                "秋", 14);

        insertRecipe(db, 15, "白露龙眼", 15, "白露",
                "https://img2.baidu.com/it/u=1766799456,343001906&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1419",
                "白露时节龙眼正甜，有\"白露吃龙眼，一颗顶只鸡\"之说。",
                "新鲜龙眼",
                "1. 龙眼洗净。\n2. 剥壳去核直接食用。\n3. 也可与银耳同炖成甜汤。",
                "秋", 15);

        insertRecipe(db, 16, "秋分蟹宴", 16, "秋分",
                "https://img0.baidu.com/it/u=479645334,3203151878&fm=253&fmt=auto&app=138&f=JPEG?w=909&h=800",
                "秋分前后蟹正肥，\"秋风起，蟹脚痒\"，品蟹赏秋是传统雅事。",
                "大闸蟹、姜醋、紫苏",
                "1. 大闸蟹刷洗干净。\n2. 腹朝上蒸15分钟，放紫苏去寒。\n3. 配姜醋蘸食。",
                "秋", 16);

        insertRecipe(db, 17, "寒露芝麻", 17, "寒露",
                "https://img2.baidu.com/it/u=1854342848,1847325946&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1066",
                "寒露时节宜食芝麻，可制芝麻糊、芝麻饼，润肺防燥。",
                "黑芝麻、糯米粉、白糖",
                "1. 芝麻炒香研碎。\n2. 加糯米粉与温水调成糊。\n3. 小火煮至浓稠，加糖即可。",
                "秋", 17);

        insertRecipe(db, 18, "霜降柿子", 18, "霜降",
                "https://img0.baidu.com/it/u=3314473524,1765179827&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "霜降吃柿子，民间认为可防秋燥，也有\"霜降吃丁，不会流鼻涕\"之说。",
                "成熟柿子",
                "1. 选软柿洗净。\n2. 可直接生食。\n3. 硬柿可温水脱涩后食用。",
                "秋", 18);

        insertRecipe(db, 19, "立冬饺子", 19, "立冬",
                "https://img1.baidu.com/it/u=2660003412,3442472697&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1054",
                "\"立冬不端饺子碗，冻掉耳朵没人管\"，北方立冬必吃饺子。",
                "面粉、猪肉、白菜、葱姜",
                "1. 和面擀皮，调猪肉白菜馅。\n2. 包成饺子。\n3. 水沸下饺，点三次冷水至浮起。",
                "冬", 19);

        insertRecipe(db, 20, "小雪腌菜", 20, "小雪",
                "https://img0.baidu.com/it/u=3453865805,3569468516&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1067",
                "小雪腌菜，北方人家在此时腌制白菜、萝卜，备冬之需。",
                "大白菜、盐、辣椒",
                "1. 白菜晒至半干。\n2. 层层抹盐入缸压实。\n3. 密封腌制20天后可食。",
                "冬", 20);

        insertRecipe(db, 21, "大雪羊肉", 21, "大雪",
                "https://img1.baidu.com/it/u=2419170953,2899665090&fm=253&fmt=auto&app=120&f=JPEG?w=800&h=1067",
                "大雪进补，羊肉汤温中暖身，是冬季御寒的经典美食。",
                "羊肉、萝卜、枸杞、姜",
                "1. 羊肉焯水去腥。\n2. 与萝卜、姜同炖1.5小时。\n3. 出锅前加枸杞、盐调味。",
                "冬", 21);

        insertRecipe(db, 22, "冬至汤圆", 22, "冬至",
                "https://img1.baidu.com/it/u=2615186461,4265643118&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=704",
                "南方冬至吃汤圆，象征团圆美满，\"冬至大如年\"。",
                "糯米粉、黑芝麻、猪油、白糖",
                "1. 黑芝麻炒香研碎，加猪油糖做馅。\n2. 糯米面团包馅搓圆。\n3. 水沸下汤圆煮至浮起。",
                "冬", 22);

        insertRecipe(db, 23, "小寒腊八粥", 23, "小寒",
                "https://img0.baidu.com/it/u=1726699408,4088429728&fm=253&fmt=auto&app=120&f=JPEG?w=913&h=800",
                "小寒前后喝腊八粥，多种谷物同煮，寓意五谷丰登、祈福纳祥。",
                "大米、小米、红豆、花生、莲子、红枣",
                "1. 豆类提前浸泡4小时。\n2. 所有食材加水大火煮沸。\n3. 转小火熬1小时至粘稠。",
                "冬", 23);

        insertRecipe(db, 24, "大寒消寒糕", 24, "大寒",
                "https://img1.baidu.com/it/u=2750470484,1182437329&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=653",
                "北京大寒食消寒糕，用糯米制成，谐音\"高\"，寓意步步高升、消寒迎春。",
                "糯米粉、红枣、红豆沙",
                "1. 糯米粉加温水和成面团。\n2. 夹入红豆沙，压成糕状。\n3. 上笼蒸20分钟，点缀红枣。",
                "冬", 24);
    }

    private void insertRecipe(SQLiteDatabase db, int id, String name, int termId, String termName,
                            String imageUrl, String description, String ingredients,
                            String steps, String season, int sortOrder) {
        ContentValues cv = new ContentValues();
        cv.put("id", id);
        cv.put("name", name);
        cv.put("term_id", termId);
        cv.put("term_name", termName);
        cv.put("image_url", imageUrl);
        cv.put("description", description);
        cv.put("ingredients", ingredients);
        cv.put("steps", steps);
        cv.put("season", season);
        cv.put("sort_order", sortOrder);
        db.insert(TABLE_RECIPES, null, cv);
    }

    public List<Recipe> getAllRecipes() {
        List<Recipe> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null, null, null, null, null, "sort_order ASC");
        while (cursor.moveToNext()) {
            list.add(cursorToRecipe(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public List<Recipe> getRecipesBySeason(String season) {
        List<Recipe> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null,
                "season=?", new String[]{season}, null, null, "sort_order ASC");
        while (cursor.moveToNext()) {
            list.add(cursorToRecipe(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public Recipe getRecipeById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null,
                "id=?", new String[]{String.valueOf(id)}, null, null, null);
        Recipe recipe = null;
        if (cursor.moveToFirst()) {
            recipe = cursorToRecipe(cursor);
        }
        cursor.close();
        db.close();
        return recipe;
    }

    public boolean addRecipeFavorite(int userId, int recipeId) {
        SQLiteDatabase db = getWritableDatabase();
        Cursor cursor = db.query(TABLE_RECIPE_FAVORITES, null,
                "user_id=? AND recipe_id=?",
                new String[]{String.valueOf(userId), String.valueOf(recipeId)},
                null, null, null);
        if (cursor.getCount() > 0) {
            cursor.close();
            db.close();
            return false;
        }
        cursor.close();
        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("recipe_id", recipeId);
        cv.put("created_at", System.currentTimeMillis());
        long result = db.insert(TABLE_RECIPE_FAVORITES, null, cv);
        db.close();
        return result != -1;
    }

    public boolean removeRecipeFavorite(int userId, int recipeId) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_RECIPE_FAVORITES, "user_id=? AND recipe_id=?",
                new String[]{String.valueOf(userId), String.valueOf(recipeId)});
        db.close();
        return rows > 0;
    }

    public boolean isRecipeFavorite(int userId, int recipeId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPE_FAVORITES, null,
                "user_id=? AND recipe_id=?",
                new String[]{String.valueOf(userId), String.valueOf(recipeId)},
                null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public List<Recipe> getRecipeFavoritesByUser(int userId) {
        List<Recipe> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String sql = "SELECT r.* FROM " + TABLE_RECIPES + " r "
                + "INNER JOIN " + TABLE_RECIPE_FAVORITES + " f ON r.id = f.recipe_id "
                + "WHERE f.user_id = ? ORDER BY f.created_at DESC";
        Cursor cursor = db.rawQuery(sql, new String[]{String.valueOf(userId)});
        while (cursor.moveToNext()) {
            Recipe recipe = cursorToRecipe(cursor);
            recipe.setFavorite(true);
            list.add(recipe);
        }
        cursor.close();
        db.close();
        return list;
    }

    private Recipe cursorToRecipe(Cursor cursor) {
        Recipe recipe = new Recipe();
        recipe.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        recipe.setName(cursor.getString(cursor.getColumnIndexOrThrow("name")));
        recipe.setTermId(cursor.getInt(cursor.getColumnIndexOrThrow("term_id")));
        recipe.setTermName(cursor.getString(cursor.getColumnIndexOrThrow("term_name")));
        recipe.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow("image_url")));
        recipe.setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")));
        recipe.setIngredients(cursor.getString(cursor.getColumnIndexOrThrow("ingredients")));
        recipe.setSteps(cursor.getString(cursor.getColumnIndexOrThrow("steps")));
        recipe.setSeason(cursor.getString(cursor.getColumnIndexOrThrow("season")));
        recipe.setSortOrder(cursor.getInt(cursor.getColumnIndexOrThrow("sort_order")));
        return recipe;
    }

    // ==================== Daily record operations ====================

    public boolean saveDailyRecord(int userId, String recordDate, String diary,
                                   boolean waterChecked, boolean exerciseChecked, boolean sleepChecked) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("user_id", userId);
        cv.put("record_date", recordDate);
        cv.put("diary", diary);
        cv.put("water_checked", waterChecked ? 1 : 0);
        cv.put("exercise_checked", exerciseChecked ? 1 : 0);
        cv.put("sleep_checked", sleepChecked ? 1 : 0);
        cv.put("updated_at", System.currentTimeMillis());

        long result = db.insertWithOnConflict(TABLE_DAILY_RECORDS, null, cv, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
        return result != -1;
    }

    public DailyRecord getDailyRecord(int userId, String recordDate) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_DAILY_RECORDS, null,
                "user_id=? AND record_date=?",
                new String[]{String.valueOf(userId), recordDate},
                null, null, null);
        DailyRecord record = null;
        if (cursor.moveToFirst()) {
            record = cursorToDailyRecord(cursor);
        }
        cursor.close();
        db.close();
        return record;
    }

    public List<DailyRecord> getDailyRecordsByUser(int userId) {
        List<DailyRecord> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_DAILY_RECORDS, null,
                "user_id=?", new String[]{String.valueOf(userId)},
                null, null, "record_date DESC");
        while (cursor.moveToNext()) {
            list.add(cursorToDailyRecord(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    private DailyRecord cursorToDailyRecord(Cursor cursor) {
        DailyRecord record = new DailyRecord();
        record.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
        record.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));
        record.setRecordDate(cursor.getString(cursor.getColumnIndexOrThrow("record_date")));
        record.setDiary(cursor.getString(cursor.getColumnIndexOrThrow("diary")));
        record.setWaterChecked(cursor.getInt(cursor.getColumnIndexOrThrow("water_checked")) == 1);
        record.setExerciseChecked(cursor.getInt(cursor.getColumnIndexOrThrow("exercise_checked")) == 1);
        record.setSleepChecked(cursor.getInt(cursor.getColumnIndexOrThrow("sleep_checked")) == 1);
        record.setUpdatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("updated_at")));
        return record;
    }
}
