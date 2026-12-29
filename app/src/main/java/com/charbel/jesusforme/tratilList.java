package com.charbel.jesusforme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.charbel.jesusforme.data.ContentRepository;

import android.widget.TextView;

public class tratilList extends AppCompatActivity {

    // {title, code}  -> add new records here only
    private Object[][] ITEMS = new Object[0][0];
    

private void BuildFor1(){
    ITEMS = new Object[][]{     
       { ContentRepository.load(this, 60001).getTitle(), 60001},
       { ContentRepository.load(this, 60002).getTitle(), 60002},
       { ContentRepository.load(this, 60003).getTitle(), 60003},
       { ContentRepository.load(this, 60004).getTitle(), 60004},
       { ContentRepository.load(this, 60005).getTitle(), 60005},
       { ContentRepository.load(this, 60006).getTitle(), 60006},
       { ContentRepository.load(this, 60007).getTitle(), 60007},
       { ContentRepository.load(this, 60008).getTitle(), 60008},
       { ContentRepository.load(this, 60009).getTitle(), 60009},
       { ContentRepository.load(this, 60010).getTitle(), 60010},
       { ContentRepository.load(this, 60011).getTitle(), 60011},
       { ContentRepository.load(this, 60012).getTitle(), 60012},
       { ContentRepository.load(this, 60013).getTitle(), 60013},
       { ContentRepository.load(this, 60014).getTitle(), 60014},
       { ContentRepository.load(this, 60015).getTitle(), 60015},
       { ContentRepository.load(this, 60016).getTitle(), 60016},
       { ContentRepository.load(this, 60017).getTitle(), 60017},
       { ContentRepository.load(this, 60018).getTitle(), 60018},
       { ContentRepository.load(this, 60019).getTitle(), 60019},
    };
};
    
private void BuildFor2(){
    ITEMS = new Object[][]{
       { ContentRepository.load(this, 60000).getTitle(), 60000},
       { ContentRepository.load(this, 60020).getTitle(), 60020 },
       { ContentRepository.load(this, 60021).getTitle(), 60021 },
       { ContentRepository.load(this, 60022).getTitle(), 60022 },
       { ContentRepository.load(this, 60023).getTitle(), 60023 },
       { ContentRepository.load(this, 60024).getTitle(), 60024 },
       { ContentRepository.load(this, 60025).getTitle(), 60025 },
       { ContentRepository.load(this, 60026).getTitle(), 60026 },
       { ContentRepository.load(this, 60027).getTitle(), 60027 },
       { ContentRepository.load(this, 60028).getTitle(), 60028 },
       { ContentRepository.load(this, 60029).getTitle(), 60029 },
       { ContentRepository.load(this, 60030).getTitle(), 60030 },
       { ContentRepository.load(this, 60031).getTitle(), 60031 },
       { ContentRepository.load(this, 60032).getTitle(), 60032 },
       { ContentRepository.load(this, 60033).getTitle(), 60033 },
       { ContentRepository.load(this, 60034).getTitle(), 60034 },
       { ContentRepository.load(this, 60035).getTitle(), 60035 },
       { ContentRepository.load(this, 60036).getTitle(), 60036 },
       { ContentRepository.load(this, 60037).getTitle(), 60037 },
       { ContentRepository.load(this, 60038).getTitle(), 60038 },
       { ContentRepository.load(this, 60039).getTitle(), 60039 },
       { ContentRepository.load(this, 60040).getTitle(), 60040 },
       { ContentRepository.load(this, 60041).getTitle(), 60041 },
       { ContentRepository.load(this, 60042).getTitle(), 60042 },
       { ContentRepository.load(this, 60043).getTitle(), 60043 },
       { ContentRepository.load(this, 60044).getTitle(), 60044 },
       { ContentRepository.load(this, 60045).getTitle(), 60045 },
       { ContentRepository.load(this, 60046).getTitle(), 60046 },
       { ContentRepository.load(this, 60047).getTitle(), 60047 },
    };
};

private void BuildFor3(){
    ITEMS = new Object[][]{
        { ContentRepository.load(this, 60048).getTitle(), 60048},
        { ContentRepository.load(this, 60049).getTitle(), 60049},
        { ContentRepository.load(this, 60050).getTitle(), 60050},
        { ContentRepository.load(this, 60051).getTitle(), 60051},
        { ContentRepository.load(this, 60052).getTitle(), 60052},
        { ContentRepository.load(this, 60053).getTitle(), 60053},
        { ContentRepository.load(this, 60054).getTitle(), 60054},
        { ContentRepository.load(this, 60055).getTitle(), 60055},
        { ContentRepository.load(this, 60056).getTitle(), 60056},
        { ContentRepository.load(this, 60057).getTitle(), 60057},
        { ContentRepository.load(this, 60058).getTitle(), 60058},
        { ContentRepository.load(this, 60059).getTitle(), 60059},
        { ContentRepository.load(this, 60060).getTitle(), 60060},
        { ContentRepository.load(this, 60061).getTitle(), 60061},
        { ContentRepository.load(this, 60062).getTitle(), 60062},
        { ContentRepository.load(this, 60063).getTitle(), 60063},
        { ContentRepository.load(this, 60064).getTitle(), 60064},
        { ContentRepository.load(this, 60065).getTitle(), 60065},
        { ContentRepository.load(this, 60066).getTitle(), 60066},
        { ContentRepository.load(this, 60067).getTitle(), 60067},
    };
};

    private void BuildFor4(){
    ITEMS = new Object[][]{
        { ContentRepository.load(this, 60068).getTitle(), 60068},
        { ContentRepository.load(this, 60069).getTitle(), 60069},
        { ContentRepository.load(this, 60070).getTitle(), 60070},
        { ContentRepository.load(this, 60071).getTitle(), 60071},
        { ContentRepository.load(this, 60072).getTitle(), 60072},
        { ContentRepository.load(this, 60073).getTitle(), 60073},
        { ContentRepository.load(this, 60074).getTitle(), 60074},
        { ContentRepository.load(this, 60075).getTitle(), 60075},
        { ContentRepository.load(this, 60076).getTitle(), 60076},
        { ContentRepository.load(this, 60077).getTitle(), 60077},
        { ContentRepository.load(this, 60078).getTitle(), 60078},
        { ContentRepository.load(this, 60079).getTitle(), 60079},
        { ContentRepository.load(this, 60080).getTitle(), 60080},
        { ContentRepository.load(this, 60081).getTitle(), 60081},
        { ContentRepository.load(this, 60082).getTitle(), 60082},
        { ContentRepository.load(this, 60083).getTitle(), 60083},
        { ContentRepository.load(this, 60084).getTitle(), 60084},
        { ContentRepository.load(this, 60085).getTitle(), 60085},
        { ContentRepository.load(this, 60086).getTitle(), 60086},
        { ContentRepository.load(this, 60087).getTitle(), 60087},
        { ContentRepository.load(this, 60088).getTitle(), 60088},
        { ContentRepository.load(this, 60089).getTitle(), 60089},
        { ContentRepository.load(this, 60090).getTitle(), 60090},
        { ContentRepository.load(this, 60091).getTitle(), 60091},
    };
};

  private void BuildFor5(){
    ITEMS = new Object[][]{
        { ContentRepository.load(this, 60092).getTitle(), 60092},
        { ContentRepository.load(this, 60093).getTitle(), 60093},
        { ContentRepository.load(this, 60094).getTitle(), 60094},
        { ContentRepository.load(this, 60095).getTitle(), 60095},
        { ContentRepository.load(this, 60096).getTitle(), 60096},
        { ContentRepository.load(this, 60097).getTitle(), 60097},
        { ContentRepository.load(this, 60098).getTitle(), 60098},
        { ContentRepository.load(this, 60099).getTitle(), 60099},
        { ContentRepository.load(this, 60100).getTitle(), 60100},
        { ContentRepository.load(this, 60101).getTitle(), 60101},
        { ContentRepository.load(this, 60102).getTitle(), 60102},
        { ContentRepository.load(this, 60103).getTitle(), 60103},
        { ContentRepository.load(this, 60104).getTitle(), 60104},
        { ContentRepository.load(this, 60105).getTitle(), 60105},
        { ContentRepository.load(this, 60106).getTitle(), 60106},
        { ContentRepository.load(this, 60107).getTitle(), 60107},
        { ContentRepository.load(this, 60108).getTitle(), 60108},
        { ContentRepository.load(this, 60109).getTitle(), 60109},
        { ContentRepository.load(this, 60110).getTitle(), 60110},
        { ContentRepository.load(this, 60111).getTitle(), 60111},
        { ContentRepository.load(this, 60112).getTitle(), 60112},
        { ContentRepository.load(this, 60113).getTitle(), 60113},
        { ContentRepository.load(this, 60114).getTitle(), 60114},
        { ContentRepository.load(this, 60115).getTitle(), 60115},
        { ContentRepository.load(this, 60116).getTitle(), 60116},
        { ContentRepository.load(this, 60117).getTitle(), 60117},
        { ContentRepository.load(this, 60118).getTitle(), 60118},
        { ContentRepository.load(this, 60119).getTitle(), 60119},
        { ContentRepository.load(this, 60120).getTitle(), 60120},
        { ContentRepository.load(this, 60121).getTitle(), 60121},
        { ContentRepository.load(this, 60122).getTitle(), 60122},
        { ContentRepository.load(this, 60123).getTitle(), 60123},
        { ContentRepository.load(this, 60124).getTitle(), 60124},
    };
};
		
  private void BuildFor6(){
    ITEMS = new Object[][]{		 
        { ContentRepository.load(this, 60125).getTitle(), 60125},
        { ContentRepository.load(this, 60127).getTitle(), 60127},
        { ContentRepository.load(this, 60128).getTitle(), 60128},
        { ContentRepository.load(this, 60129).getTitle(), 60129},
        { ContentRepository.load(this, 60130).getTitle(), 60130},
        { ContentRepository.load(this, 60131).getTitle(), 60131},
        { ContentRepository.load(this, 60132).getTitle(), 60132},
        { ContentRepository.load(this, 60133).getTitle(), 60133},
        { ContentRepository.load(this, 60134).getTitle(), 60134},
        { ContentRepository.load(this, 60135).getTitle(), 60135},
        { ContentRepository.load(this, 60136).getTitle(), 60136},
        { ContentRepository.load(this, 60137).getTitle(), 60137},
        { ContentRepository.load(this, 60138).getTitle(), 60138},
        { ContentRepository.load(this, 60139).getTitle(), 60139},
        { ContentRepository.load(this, 60140).getTitle(), 60140},
        { ContentRepository.load(this, 60141).getTitle(), 60141},
        { ContentRepository.load(this, 60142).getTitle(), 60142},
        { ContentRepository.load(this, 60143).getTitle(), 60143},
        { ContentRepository.load(this, 60144).getTitle(), 60144},
        { ContentRepository.load(this, 60145).getTitle(), 60145},
        { ContentRepository.load(this, 60146).getTitle(), 60146},
        { ContentRepository.load(this, 60147).getTitle(), 60147},
        { ContentRepository.load(this, 60148).getTitle(), 60148},
        { ContentRepository.load(this, 60149).getTitle(), 60149},
        { ContentRepository.load(this, 60150).getTitle(), 60150},
        { ContentRepository.load(this, 60151).getTitle(), 60151},
        { ContentRepository.load(this, 60152).getTitle(), 60152},
        { ContentRepository.load(this, 60153).getTitle(), 60153},
        { ContentRepository.load(this, 60154).getTitle(), 60154},
        { ContentRepository.load(this, 60155).getTitle(), 60155},
        { ContentRepository.load(this, 60156).getTitle(), 60156},
        { ContentRepository.load(this, 60157).getTitle(), 60157},
        { ContentRepository.load(this, 60158).getTitle(), 60158},
    };
};


	
  private void BuildFor7(){
    ITEMS = new Object[][]{		
        { ContentRepository.load(this, 60159).getTitle(), 60159},
        { ContentRepository.load(this, 60160).getTitle(), 60160},
        { ContentRepository.load(this, 60161).getTitle(), 60161},
        { ContentRepository.load(this, 60162).getTitle(), 60162},
        { ContentRepository.load(this, 60163).getTitle(), 60163},
        { ContentRepository.load(this, 60164).getTitle(), 60164},
        { ContentRepository.load(this, 60165).getTitle(), 60165},
        { ContentRepository.load(this, 60166).getTitle(), 60166},
        { ContentRepository.load(this, 60167).getTitle(), 60167},
        { ContentRepository.load(this, 60168).getTitle(), 60168},
        { ContentRepository.load(this, 60169).getTitle(), 60169},
        { ContentRepository.load(this, 60170).getTitle(), 60170},
        { ContentRepository.load(this, 60171).getTitle(), 60171},
        { ContentRepository.load(this, 60172).getTitle(), 60172},
        { ContentRepository.load(this, 60173).getTitle(), 60173},
        { ContentRepository.load(this, 60174).getTitle(), 60174},
        { ContentRepository.load(this, 60175).getTitle(), 60175},
        { ContentRepository.load(this, 60176).getTitle(), 60176},
        { ContentRepository.load(this, 60177).getTitle(), 60177},
        { ContentRepository.load(this, 60178).getTitle(), 60178},
        { ContentRepository.load(this, 60179).getTitle(), 60179},
    };
};

	  private void BuildFor8(){
    ITEMS = new Object[][]{		
        { ContentRepository.load(this, 60180).getTitle(), 60180},
        { ContentRepository.load(this, 60181).getTitle(), 60181},
        { ContentRepository.load(this, 60182).getTitle(), 60182},
        { ContentRepository.load(this, 60183).getTitle(), 60183},
        { ContentRepository.load(this, 60184).getTitle(), 60184},
        { ContentRepository.load(this, 60185).getTitle(), 60185},
        { ContentRepository.load(this, 60186).getTitle(), 60186},
        { ContentRepository.load(this, 60187).getTitle(), 60187},
        { ContentRepository.load(this, 60188).getTitle(), 60188},
        { ContentRepository.load(this, 60189).getTitle(), 60189},
        { ContentRepository.load(this, 60190).getTitle(), 60190},
        { ContentRepository.load(this, 60191).getTitle(), 60191},
        { ContentRepository.load(this, 60192).getTitle(), 60192},
        { ContentRepository.load(this, 60193).getTitle(), 60193},
        { ContentRepository.load(this, 60194).getTitle(), 60194},
        { ContentRepository.load(this, 60195).getTitle(), 60195},
        { ContentRepository.load(this, 60196).getTitle(), 60196},
        { ContentRepository.load(this, 60197).getTitle(), 60197},
        { ContentRepository.load(this, 60198).getTitle(), 60198},
        { ContentRepository.load(this, 60199).getTitle(), 60199},
        { ContentRepository.load(this, 60200).getTitle(), 60200},
        { ContentRepository.load(this, 60201).getTitle(), 60201},
        { ContentRepository.load(this, 60202).getTitle(), 60202},
        { ContentRepository.load(this, 60203).getTitle(), 60203},
        { ContentRepository.load(this, 60204).getTitle(), 60204},
        { ContentRepository.load(this, 60205).getTitle(), 60205},
        { ContentRepository.load(this, 60206).getTitle(), 60206},
        { ContentRepository.load(this, 60207).getTitle(), 60207},
        { ContentRepository.load(this, 60208).getTitle(), 60208},
        { ContentRepository.load(this, 60209).getTitle(), 60209},
    };
};

	  private void BuildFor9(){
    ITEMS = new Object[][]{		
        { ContentRepository.load(this, 60210).getTitle(), 60210},
        { ContentRepository.load(this, 60211).getTitle(), 60211},
        { ContentRepository.load(this, 60212).getTitle(), 60212},
        { ContentRepository.load(this, 60213).getTitle(), 60213},
        { ContentRepository.load(this, 60214).getTitle(), 60214},
        { ContentRepository.load(this, 60215).getTitle(), 60215},
        { ContentRepository.load(this, 60216).getTitle(), 60216},
        { ContentRepository.load(this, 60217).getTitle(), 60217},
        { ContentRepository.load(this, 60218).getTitle(), 60218},
        { ContentRepository.load(this, 60219).getTitle(), 60219},
        { ContentRepository.load(this, 60220).getTitle(), 60220},
        { ContentRepository.load(this, 60221).getTitle(), 60221},
        { ContentRepository.load(this, 60222).getTitle(), 60222},
        { ContentRepository.load(this, 60223).getTitle(), 60223},
        { ContentRepository.load(this, 60224).getTitle(), 60224},
        { ContentRepository.load(this, 60225).getTitle(), 60225},
        { ContentRepository.load(this, 60226).getTitle(), 60226},
        { ContentRepository.load(this, 60227).getTitle(), 60227},
    };
};
	
    
	  private void BuildFor10(){
    ITEMS = new Object[][]{	
         { ContentRepository.load(this, 60228).getTitle(),  60228},
         { ContentRepository.load(this, 60229).getTitle(),  60229},
         { ContentRepository.load(this, 60230).getTitle(),  60230},
         { ContentRepository.load(this, 60231).getTitle(),  60231},
         { ContentRepository.load(this, 60232).getTitle(),  60232},
         { ContentRepository.load(this, 60233).getTitle(),  60233},
         { ContentRepository.load(this, 60234).getTitle(),  60234},
         { ContentRepository.load(this, 60235).getTitle(),  60235},
         { ContentRepository.load(this, 60236).getTitle(),  60236},
         { ContentRepository.load(this, 60237).getTitle(),  60237},
         { ContentRepository.load(this, 60238).getTitle(),  60238},
         { ContentRepository.load(this, 60239).getTitle(),  60239},
         { ContentRepository.load(this, 60240).getTitle(),  60240},
         { ContentRepository.load(this, 60241).getTitle(),  60241},
         { ContentRepository.load(this, 60242).getTitle(),  60242},
         { ContentRepository.load(this, 60243).getTitle(),  60243},
         { ContentRepository.load(this, 60244).getTitle(),  60244},
         { ContentRepository.load(this, 60245).getTitle(),  60245},
         { ContentRepository.load(this, 60246).getTitle(),  60246},
         { ContentRepository.load(this, 60247).getTitle(),  60247},
    };
};

	  private void BuildFor11(){
    ITEMS = new Object[][]{	
         { ContentRepository.load(this, 60248).getTitle(),  60248},
         { ContentRepository.load(this, 60249).getTitle(),  60249},
         { ContentRepository.load(this, 60250).getTitle(),  60250},
         { ContentRepository.load(this, 60251).getTitle(),  60251},
         { ContentRepository.load(this, 60252).getTitle(),  60252},
         { ContentRepository.load(this, 60253).getTitle(),  60253},
         { ContentRepository.load(this, 60254).getTitle(),  60254},
         { ContentRepository.load(this, 60255).getTitle(),  60255},
         { ContentRepository.load(this, 60256).getTitle(),  60256},
         { ContentRepository.load(this, 60257).getTitle(),  60257},
         { ContentRepository.load(this, 60258).getTitle(),  60258},
         { ContentRepository.load(this, 60259).getTitle(),  60259},
         { ContentRepository.load(this, 60260).getTitle(),  60260},
         { ContentRepository.load(this, 60261).getTitle(),  60261},
         { ContentRepository.load(this, 60262).getTitle(),  60262},
         { ContentRepository.load(this, 60263).getTitle(),  60263},
         { ContentRepository.load(this, 60264).getTitle(),  60264},
         { ContentRepository.load(this, 60265).getTitle(),  60265},
         { ContentRepository.load(this, 60266).getTitle(),  60266},
         { ContentRepository.load(this, 60267).getTitle(),  60267},
         { ContentRepository.load(this, 60268).getTitle(),  60268},
    };
};
        
        
    private void BuildFor12() {
    ITEMS = new Object[][]{	      
         { ContentRepository.load(this, 60269).getTitle(),  60269},
         { ContentRepository.load(this, 60270).getTitle(),  60270},
         { ContentRepository.load(this, 60271).getTitle(),  60271},
         { ContentRepository.load(this, 60272).getTitle(),  60272},
         { ContentRepository.load(this, 60273).getTitle(),  60273},
         { ContentRepository.load(this, 60274).getTitle(),  60274},
         { ContentRepository.load(this, 60275).getTitle(),  60275},
         { ContentRepository.load(this, 60276).getTitle(),  60276},
         { ContentRepository.load(this, 60277).getTitle(),  60277},
         { ContentRepository.load(this, 60278).getTitle(),  60278},
         { ContentRepository.load(this, 60279).getTitle(),  60279},
         { ContentRepository.load(this, 60280).getTitle(),  60280},
         { ContentRepository.load(this, 60281).getTitle(),  60281},
         { ContentRepository.load(this, 60282).getTitle(),  60282},
         { ContentRepository.load(this, 60283).getTitle(),  60283},
         { ContentRepository.load(this, 60284).getTitle(),  60284},
         { ContentRepository.load(this, 60285).getTitle(),  60285},
    };
};
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tratil_list);

        TextView title = findViewById(R.id.title);
        title.setText(staticVar.cameFromListTitle);

        switch(staticVar.cameFromListcode) {
            case 1:  BuildFor1();  break;
            case 2:  BuildFor2();  break;
            case 3:  BuildFor3();  break;
            case 4:  BuildFor4();  break;
            case 5:  BuildFor5();  break;
            case 6:  BuildFor6();  break;
				// ===========================				
            case 7:  BuildFor7();  break;
            case 8:  BuildFor8();  break;
            case 9:  BuildFor9();  break;
				// ===========================				
            case 10:  BuildFor10();  break;
            case 11:  BuildFor11();  break;
            case 12:  BuildFor12();  break;
				
            default:  BuildFor1();
        }
              
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                goBack();
            }
        });

        findViewById(R.id.backList).setOnClickListener(v -> goBack());

        String[] titles = new String[ITEMS.length];
        for (int i = 0; i < ITEMS.length; i++) {
            titles[i] = ""+(i+1)+ " - " +( (String) ITEMS[i][0]);
        }

        ListView listView = findViewById(R.id.tratilListView);
        listView.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, titles));

        listView.setOnItemClickListener((parent, view, position, id) -> {
            staticVar.code = (int) ITEMS[position][1];
            staticVar.cameFromList = true;
            startActivity(new Intent(tratilList.this, dynamicAct.class));
            finish();
        });
    }

    private void goBack() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
