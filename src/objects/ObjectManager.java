
package objects;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import entities.Player;
import gamestates.Playing;
import build.me.up.group.project.Game;
import utilz.LoadSave;
import static utilz.Constants.ObjectConstant.*;


public class ObjectManager {

	
	private BufferedImage[][] coinImgs, containerImgs,spikeImgs,starImgs, armorImgs, woodspImgs, metalspImgs, fireImgs;
        private Playing playing;
	private ArrayList<Coin> coins;
	private ArrayList<GameContainer> containers;
        private ArrayList<Spike> spikes;
        private ArrayList<Star> stars;
	private ArrayList<Armor>armors;
        private ArrayList<WoodSP> woodsp;
        private ArrayList<MetalSP> metalsp;
        private ArrayList<Fire> fire;
        
	public ObjectManager(Playing playing) {
		this.playing = playing;
		loadImgs();
        
        spikes = new ArrayList<>();
        coins = new ArrayList<>(); // Initialize coins ArrayList
        containers = new ArrayList<>(); // Initialize container ArrayList
        stars = new ArrayList<>();
        armors = new ArrayList<>();
        woodsp = new ArrayList<>();
        metalsp = new ArrayList<>();
        fire = new ArrayList<>();
        //portals = new ArrayList<>(); // Initialize portals ArrayList

        // Adjusted portal positions
       /* portals.add(new Portal(300, 300, GREEN_PORTAL));
        portals.add(new Portal(100, 400, PURPLE_PORTAL));
        portals.add(new Portal(300, 300, BLUE_PORTAL));
        portals.add(new Portal(100, 400, RED_PORTAL));*/
        
        stars.add(new Star(1000, 400, STAR));
        stars.add(new Star(200, 400, STAR1));
        coins.add(new Coin(300, 400, HEART_COIN));
        //coins.add(new Coin(300, 400, GOLD_COIN));
        armors.add(new Armor(900, 400, HEART));
        armors.add(new Armor (400,400,ARMOR));
        metalsp.add(new MetalSP (800,469,METALSP));
        metalsp.add(new MetalSP (250,469,METALSP));
        woodsp.add(new WoodSP (800,454,WOODSP));
        fire.add(new Fire (740,414,FIRETRAP));
        fire.add(new Fire (440,414,FIRETRAP));
        containers.add(new GameContainer(550, 444, BARREL)); // Adjusted Y-coordinate
        containers.add(new GameContainer(250, 454, BOX)); // Adjusted Y-coordinate
        
       // spikes.add(new Spike(200,454,SPIKE));
       
        //spikes.add(new Spike(800,454,SPIKE));
	}
        public void checkSpikesTouched(Player p){
        for(Spike s: spikes) {
               if (s.isActive()) {
				if (p.getHitbox().intersects(s.getHitbox())) {			
					applySpikeEffectToPlayer(s);

				}
			}}
        for(WoodSP w: woodsp){ 
               if (w.isActive()) {
				if (p.getHitbox().intersects(w.getHitbox())) {			
					applySpikeEffectToPlayer(w);

				}
			}}
      /*  for(MetalSP m: metalsp){
               if (m.isActive()) {
				if (p.getHitbox().intersects(m.getHitbox())) {			
					applySpikeEffectToPlayer(m);
                                     
				}
			}}*/
        } 
         public void checkMetalsTouched(Player p){
             for(MetalSP m: metalsp){
               if (m.isActive()) {
				if (p.getHitbox().intersects(m.getHitbox())) {			
					applySpikeEffectToPlayer(m);
                                     
				}
			}}
         }
         public void checkFireTouched(Player p){
             for(Fire f: fire){
               if (f.isActive()) {
				if (p.getHitbox().intersects(f.getHitbox())) {			
					applyFireEffectToPlayer(f);
                                     
				}
			}}
         }
       public void applySpikeEffectToPlayer(Spike s) {
           
		if (s.getObjType() == SPIKE)
                    if(Player.currentDef > 1)
			playing.getPlayer().changeDef(SPIKE_VALUE);
		    else
                        playing.getPlayer().changeHealth(SPIKE_VALUE);
	}      
       public void applySpikeEffectToPlayer(MetalSP m) {
           
		if (m.getObjType() == METALSP)
                    if(Player.currentDef > 1)
			playing.getPlayer().changeDef(SPIKE_VALUE);
		    else
                        playing.getPlayer().changeHealth(SPIKE_VALUE);
	}      
       public void applySpikeEffectToPlayer(WoodSP w) {
           
		if (w.getObjType() == WOODSP)
                    if(Player.currentDef > 1)
			playing.getPlayer().changeDef(SPIKE_VALUE);
		    else
                        playing.getPlayer().changeHealth(SPIKE_VALUE);
	}      
       
        public void applyFireEffectToPlayer(Fire f) {
           
		if (f.getObjType() == FIRETRAP)
                    if(Player.currentDef > 1)
			playing.getPlayer().changeDef(FIRE_VALUE);
		    else
                        playing.getPlayer().changeHealth(FIRE_VALUE);
	}      
       
	public void checkObjectTouched(Rectangle2D.Float hitbox) {
		for (Coin c : coins)
			if (c.isActive()) {
				if (hitbox.intersects(c.getHitbox())) {
					c.setActive(false);
					applyEffectToPlayer(c);
				}
			}
                
	}
        public void checkArmorTouched(Rectangle2D.Float hitbox) {
		for (Armor a : armors)
			if (a.isActive()) {
				if (hitbox.intersects(a.getHitbox())) {
					a.setActive(false);
					applyArmorEffectToPlayer(a);
				}
			}
                
	}
     
        public void applyStarEffectToPlayer(Star sr) {
		if (sr.getObjType() == STAR || sr.getObjType() == STAR1)
			playing.getPlayer().changeScore(STAR_VALUE);     
	}
         public void applyArmorEffectToPlayer(Armor a) {
		if (a.getObjType() == ARMOR)
			playing.getPlayer().changeDef(ARMOR_VALUE);  
                else
                    playing.getPlayer().changeHealth(HEART_VALUE);  
	}
	public void applyEffectToPlayer(Coin c) {
		if (c.getObjType() == GOLD_COIN)
			playing.getPlayer().changeHealth(GOLD_COIN_VALUE);
                else 
			playing.getPlayer().changePower(HEART_COIN_VALUE);
               
	}

	public void checkContainerTouched(Rectangle2D.Float hitbox) {
		for (GameContainer gc : containers)
			if (gc.isActive() && !gc.doAnimation) {
				if (gc.getHitbox().intersects(hitbox)) {
					gc.setAnimation(true);
					int type = 0;
					if (gc.getObjType() == BARREL)
						type = 1;
					coins.add(new Coin((int) (gc.getHitbox().x + gc.getHitbox().width / 2), 
                                                (int) (gc.getHitbox().y-gc.getHitbox().height/2), type));
					return;
				}
                               
			}
	}

	public void loadObjects() {
		coins = new ArrayList<>();
		containers = new ArrayList<>();
                spikes = new ArrayList<>();
		stars = new ArrayList<>();
                armors = new ArrayList<>();
                woodsp = new ArrayList<>();
                metalsp = new ArrayList<>();
                fire = new ArrayList<>();
	}

	private void loadImgs() {
		BufferedImage potionSprite = LoadSave.GetSpriteAtlas(LoadSave.COIN_ATLAS);
		coinImgs = new BufferedImage[2][10];

		for (int j = 0; j < coinImgs.length; j++)
			for (int i = 0; i < coinImgs[j].length; i++)
				coinImgs[j][i] = potionSprite.getSubimage((int) (52.7 * i), (int) (53.5 * j), (int) 52.7, (int) 53.5);

		BufferedImage containerSprite = LoadSave.GetSpriteAtlas(LoadSave.CONTAINER_ATLAS);
		containerImgs = new BufferedImage[2][8];

		for (int j = 0; j < containerImgs.length; j++)
			for (int i = 0; i < containerImgs[j].length; i++)
				containerImgs[j][i] = containerSprite.getSubimage(40 * i, 30 * j, 40, 30);
                
                BufferedImage spikeSprite = LoadSave.GetSpriteAtlas(LoadSave.WOOD_TRAP);
		spikeImgs = new BufferedImage[2][14];

		for (int j = 0; j < spikeImgs.length; j++)
			for (int i = 0; i < spikeImgs[j].length; i++)
				spikeImgs[j][i] = spikeSprite.getSubimage((int) (53.9 * i), 154 * j, (int) 53.9,154);
                
                BufferedImage starSprite = LoadSave.GetSpriteAtlas(LoadSave.STAR_ATLAS);
		starImgs = new BufferedImage[2][9];

		for (int j = 0; j < starImgs.length; j++)
			for (int i = 0; i < starImgs[j].length; i++)
				starImgs[j][i] = starSprite.getSubimage(133 * i, 115 * j, 133,115);
                
                BufferedImage armorSprite = LoadSave.GetSpriteAtlas(LoadSave.ARMOR);
		armorImgs = new BufferedImage[2][9];

		for (int j = 0; j < armorImgs.length; j++)
			for (int i = 0; i < armorImgs[j].length; i++)
				armorImgs[j][i] = armorSprite.getSubimage((int) (103.444444444 * i), (int) (98.5 * j), (int) 103.444444444, (int) 98.5);
             
                BufferedImage woodspSprite = LoadSave.GetSpriteAtlas(LoadSave.WOODSP);
		woodspImgs = new BufferedImage[2][2];

		for (int j = 0; j < woodspImgs.length; j++)
			for (int i = 0; i < woodspImgs[j].length; i++)
				woodspImgs[j][i] = woodspSprite.getSubimage((int) (132.5 * i), (int) (244.5 * j), (int) 132.5, (int) 244.5); 
                
                BufferedImage metalspSprite = LoadSave.GetSpriteAtlas(LoadSave.METALSP);
		metalspImgs = new BufferedImage[2][2];

		for (int j = 0; j < metalspImgs.length; j++)
			for (int i = 0; i < metalspImgs[j].length; i++)
				metalspImgs[j][i] = metalspSprite.getSubimage((int) (179 * i), (int) (151.5 * j), (int) 179, (int) 151.5); 

		BufferedImage fireSprite = LoadSave.GetSpriteAtlas(LoadSave.FIRETRAP);
		fireImgs = new BufferedImage[2][8];

		for (int j = 0; j < fireImgs.length; j++)
			for (int i = 0; i < fireImgs[j].length; i++)
				fireImgs[j][i] = fireSprite.getSubimage((int) (112.125 * i), (int) (108.5 * j), (int) 112.125, (int) 108.5); 
	}

	public void update(Player player) {
            if(Playing.Easylevel==true || Playing.Hardlevel==true || Playing.Expertlevel==true){
		for (Coin c : coins)
			if (c.isActive())
				c.update();

                for (Star sr : stars)
			if (sr.isActive())
				sr.update();
                
                for(Armor a : armors)
                    if (a.isActive())
				a.update();
                
                
            if(Playing.Easylevel==true && Playing.Hardlevel == false && Playing.Expertlevel==false){

                for (GameContainer gc : containers)
			if (gc.isActive())
				gc.update();
                 for (Spike s : spikes)
			if (s.isActive())
				s.update();
                for (WoodSP w: woodsp)
                        if (w.isActive())
				w.update();
            }
            if(Playing.Easylevel==false && Playing.Hardlevel == true && Playing.Expertlevel==false){
               for(MetalSP m: metalsp)
                    if(m.isActive())
                                m.update();
            }
            if(Playing.Easylevel==false && Playing.Hardlevel == false && Playing.Expertlevel==true){
               for(Fire f: fire)
                    if(f.isActive())
                                f.update();}
            }
            

	}



	

	public void draw(Graphics g, int xLvlOffset) {
            if(Playing.Easylevel==true || Playing.Hardlevel==true || Playing.Expertlevel==true){
		drawCoins(g, xLvlOffset);
                drawStars(g,xLvlOffset);
                drawArmors(g,xLvlOffset);            
            }if(Playing.Easylevel==true){
                drawContainers(g, xLvlOffset);
                drawWoodSP(g,xLvlOffset);
                drawSpikes(g,xLvlOffset);
            }if(Playing.Hardlevel == true){
                drawMetalSP(g,xLvlOffset);
                
            }if(Playing.Expertlevel == true){
                drawFire(g,xLvlOffset);
                
            }
                
	}

	

	

	private void drawContainers(Graphics g, int xLvlOffset) {
		for (GameContainer gc : containers)
			if (gc.isActive()) {
				int type = 0;
				if (gc.getObjType() == BARREL){
					type = 1;
				g.drawImage(containerImgs[type][gc.getAniIndex()],
                                        (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset), 
                                        (int) (gc.getHitbox().y - gc.getyDrawOffset()), 
                                        CONTAINER_WIDTH,
					CONTAINER_HEIGHT, null);}
                                else{
                                    g.drawImage(containerImgs[type][gc.getAniIndex()],
                                        (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset), 
                                        (int) (gc.getHitbox().y - gc.getyDrawOffset()), 
                                        CONTAINER_WIDTH,
					CONTAINER_HEIGHT, null);
                                        
                                        }
			}
	}

	public void drawCoins(Graphics g, int xLvlOffset) {
		for (Coin c : coins)
			if (c.isActive()) {
				int type = 0;
				if (c.getObjType() == GOLD_COIN){
					type = 1;
				g.drawImage(coinImgs[type][c.getAniIndex()], 
                                        (int) (c.getHitbox().x - c.getxDrawOffset() - xLvlOffset), 
                                        (int) (c.getHitbox().y - c.getyDrawOffset()), 
                                        COIN_WIDTH, COIN_HEIGHT,
						null);}
                                else{
                                    g.drawImage(coinImgs[type][c.getAniIndex()], 
                                        (int) (c.getHitbox().x - c.getxDrawOffset() - xLvlOffset), 
                                        (int) (c.getHitbox().y - c.getyDrawOffset()), 
                                        COIN_WIDTH, COIN_HEIGHT,
						null);
                                }
                                
			}
	}
        public void drawArmors(Graphics g, int xLvlOffset) {
		for (Armor a : armors)
			if (a.isActive()) {
				int type = 0;
				if (a.getObjType() == HEART){
					type = 1;
				g.drawImage(armorImgs[type][a.getAniIndex()], 
                                        (int) (a.getHitbox().x - a.getxDrawOffset() - xLvlOffset), 
                                        (int) (a.getHitbox().y - a.getyDrawOffset()), 
                                        ARMOR_WIDTH, ARMOR_HEIGHT,
						null);}
                                else{
                                    g.drawImage(armorImgs[type][a.getAniIndex()], 
                                        (int) (a.getHitbox().x - a.getxDrawOffset() - xLvlOffset), 
                                        (int) (a.getHitbox().y - a.getyDrawOffset()), 
                                        ARMOR_WIDTH, ARMOR_HEIGHT,
						null);
                                }
                                
			}
	}
        public void drawWoodSP(Graphics g, int xLvlOffset) {
		for (WoodSP w : woodsp)
			if (w.isActive()) {
				int type = 1;
				if (w.getObjType() == WOODSP){
					type = 0;
				g.drawImage(woodspImgs[type][w.getAniIndex()], 
                                        (int) (w.getHitbox().x - w.getxDrawOffset() - xLvlOffset), 
                                        (int) (w.getHitbox().y - w.getyDrawOffset()), 
                                        WOODSP_WIDTH, 
                                        WOODSP_HEIGHT,
						null);}
                          else{
                                    g.drawImage(woodspImgs[type][w.getAniIndex()], 
                                        (int) (w.getHitbox().x - w.getxDrawOffset() - xLvlOffset), 
                                        (int) (w.getHitbox().y - w.getyDrawOffset()), 
                                        WOODSP_WIDTH, 
                                        WOODSP_HEIGHT,
						null);
                                }
			}
	}
         public void drawMetalSP(Graphics g, int xLvlOffset) {
		for (MetalSP m : metalsp)
			if (m.isActive()) {
				int type = 1;
				if (m.getObjType() == METALSP){
					type = 0;
				g.drawImage(metalspImgs[type][m.getAniIndex()], 
                                        (int) (m.getHitbox().x - m.getxDrawOffset() - xLvlOffset), 
                                        (int) (m.getHitbox().y - m.getyDrawOffset()), 
                                        METALSP_WIDTH-200, 
                                        METALSP_HEIGHT-200,
						null);}
                                else{
                                    g.drawImage(metalspImgs[type][m.getAniIndex()], 
                                        (int) (m.getHitbox().x - m.getxDrawOffset() - xLvlOffset), 
                                        (int) (m.getHitbox().y - m.getyDrawOffset()), 
                                        METALSP_WIDTH-200, 
                                        METALSP_HEIGHT-200,
						null);
                                }
 
			}
	}
         public void drawFire(Graphics g, int xLvlOffset) {
		for (Fire f : fire)
			if (f.isActive()) {
				int type = 1;
				if (f.getObjType() == FIRETRAP){
					type = 0;
				g.drawImage(fireImgs[type][f.getAniIndex()], 
                                        (int) (f.getHitbox().x - f.getxDrawOffset() - xLvlOffset), 
                                        (int) (f.getHitbox().y - f.getyDrawOffset()), 
                                        FIRETRAP_WIDTH ,
                                        FIRETRAP_HEIGHT,
						null);}
                                else{
                                    g.drawImage(metalspImgs[type][f.getAniIndex()], 
                                        (int) (f.getHitbox().x - f.getxDrawOffset() - xLvlOffset), 
                                        (int) (f.getHitbox().y - f.getyDrawOffset()), 
                                        FIRETRAP_WIDTH, 
                                        FIRETRAP_HEIGHT,
						null);
                                }
 
			}
	}
        private void drawSpikes(Graphics g, int xLvlOffset) {
		for (Spike s : spikes)
			if (s.isActive()) {
				int type = 0;
				if (s.getObjType() == SPIKE){
					type = 1;
				g.drawImage(spikeImgs[type][s.getAniIndex()], 
                                        (int) (s.getHitbox().x - s.getxDrawOffset() - xLvlOffset), 
                                        (int) (s.getHitbox().y - s.getyDrawOffset()), 
                                        SPIKE_WIDTH, SPIKE_HEIGHT,
						null);}                   
			else{
                                    g.drawImage(spikeImgs[type][s.getAniIndex()], 
                                        (int) (s.getHitbox().x - s.getxDrawOffset() - xLvlOffset), 
                                        (int) (s.getHitbox().y - s.getyDrawOffset()), 
                                        SPIKE_WIDTH, SPIKE_HEIGHT,
						null);
                                }   }
	}
         private void drawStars(Graphics g, int xLvlOffset) {
		for (Star sr : stars)
			if (sr.isActive()) {
				int type = 0;
				if (sr.getObjType() == STAR){
					type = 0;
				g.drawImage(starImgs[type][sr.getAniIndex()], 
                                        (int) (sr.getHitbox().x - sr.getxDrawOffset() - xLvlOffset), 
                                        (int) (sr.getHitbox().y - sr.getyDrawOffset()), 
                                        STAR_WIDTH, STAR_HEIGHT,
						null);}                   
                        else{
                                    g.drawImage(starImgs[type][sr.getAniIndex()], 
                                        (int) (sr.getHitbox().x - sr.getxDrawOffset() - xLvlOffset), 
                                        (int) (sr.getHitbox().y - sr.getyDrawOffset()), 
                                        STAR_WIDTH, STAR_HEIGHT,
						null);
                                } 
         }}

	public void resetAllObjects() {
		
		for (Coin c : coins)
			c.reset();
		for (GameContainer gc : containers)
			gc.reset();
                for (Spike s:spikes)
                        s.reset();
                for (Star sr:stars)
                        sr.reset();
                for(Armor a: armors)
                        a.reset();
                for(WoodSP w: woodsp)
                        w.reset();
                for(MetalSP m: metalsp)
                        m.reset();
		for(Fire f: fire)
                        f.reset();
	}

    public void checkStarTouched(Rectangle2D.Float hitbox) {
     
		for (Star sr : stars)
			if (sr.isActive()) {
				if (hitbox.intersects(sr.getHitbox())) {
					sr.setActive(false);
					applyStarEffectToPlayer(sr);
				}
			}
                
	}
    }

    



/*import build.me.up.group.project.Game;
import gamestates.Playing;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import utilz.LoadSave;
import static utilz.Constants.ObjectConstant.*;

public class ObjectManager {
    private BufferedImage[][] coinImgs,containerImgs,portalImgs;
    private ArrayList<Coin> coins;
    private ArrayList<GameContainer> containers;
    private ArrayList<Portal> portals;
    private Playing playing;

   public ObjectManager(Playing playing) {
        this.playing = playing;
        loadImgs();
        coins = new ArrayList<>(); // Initialize coins ArrayList
        containers = new ArrayList<>(); // Initialize container ArrayList
        portals = new ArrayList<>(); // Initialize portals ArrayList

        // Adjusted portal positions
        portals.add(new Portal(300, 300, GREEN_PORTAL));
        portals.add(new Portal(100, 400, PURPLE_PORTAL));
        portals.add(new Portal(300, 300, BLUE_PORTAL));
        portals.add(new Portal(100, 400, RED_PORTAL));
        
        coins.add(new Coin(300, 300, GOLD_COIN));
        coins.add(new Coin(100, 400, HEART_COIN));

        containers.add(new GameContainer(200, 400, BARREL)); // Adjusted Y-coordinate
        containers.add(new GameContainer(400, 450, BOX)); // Adjusted Y-coordinate
    }
    public void checkObjectTouched(Rectangle2D.Float hitbox) {
    for (Coin c : coins)
			if (c.isActive()) {
				if (hitbox.intersects(c.getHitbox())) {
					c.setActive(false);
					applyEffectToPlayer(c);
				}
			}
    
}

public void applyEffectToPlayer(Coin c) {
    if (c.getObjType() == GOLD_COIN) {
        if (playing != null && playing.getPlayer() != null) {
            playing.getPlayer().changeHealth(GOLD_COIN_VALUE);
            System.out.println("punuin");
        }
    } else {
        if (playing != null && playing.getPlayer() != null) {
            playing.getPlayer().changePower(HEART_COIN_VALUE);
            System.out.println("punuin pa");
        }
    }
}

    public void checkContainerTouched(Rectangle2D.Float hitbox) {
    if (containers != null && !containers.isEmpty() && coins != null) {
        for (GameContainer gc : containers) {
            if (gc != null && gc.isActive()) {
                if (gc.getHitbox() != null && hitbox != null && hitbox.intersects(gc.getHitbox())) {
                    gc.setAnimation(true);
                    int type = 0;
                    if (gc.getObjType() == BARREL) {
                        type = 1;
                    }
                    coins.add(new Coin((int) (gc.getHitbox().x + gc.getHitbox().width / 2),
                                       (int) (gc.getHitbox().y + gc.getHitbox().height / 4),
                                       type));
                    return;
                }
            }
        }
    }
}

    
    private void loadImgs() {
       BufferedImage coinSprite = LoadSave.GetSpriteAtlas(LoadSave.COIN_ATLAS);
       coinImgs = new BufferedImage[2][10];
       
       for(int j = 0; j < coinImgs.length; j++)
           for(int i = 0; i < coinImgs[j].length; i++)
               coinImgs[j][i] = coinSprite.getSubimage((int) (i*52.7), (int) (j*53.5), (int) 52.7, (int) 53.5);
      
       
       BufferedImage portalsSprite = LoadSave.GetSpriteAtlas(LoadSave.PORTALS);
       portalImgs = new BufferedImage[4][8];
       
       for(int j = 0; j < portalImgs.length; j++)
           for(int i = 0; i < portalImgs[j].length; i++)
               portalImgs[j][i] = portalsSprite.getSubimage((int) (i*118.625), (int) (j*124.5), (int)118.625, (int) 124.5);
       
       BufferedImage containerSprite = LoadSave.GetSpriteAtlas(LoadSave.CONTAINER_ATLAS);
       containerImgs = new BufferedImage[2][8];
       
       for(int j = 0; j < containerImgs.length; j++)
           for(int i = 0; i < containerImgs[j].length; i++)
               containerImgs[j][i] = containerSprite.getSubimage(i*40, j*30, 40,30);
    }
    
    public void update(){
        for(Coin c:coins)
          if(c.isActive())
                c.update();
        
        for(GameContainer gc:containers)
        if(gc.isActive())
                gc.update();
        
      /*  for(Portal p:portals)
          if(p.isActive())
                p.update();*/
        
   /* }
    public void draw(Graphics g, int xLvlOffset) {
        drawCoins(g, xLvlOffset);
        drawContainers(g, xLvlOffset);
      // drawPortals(g,xLvlOffset);
    }

     private void drawCoins(Graphics g, int xLvlOffset) {
        for (Coin c : coins) {
            if (c.isActive()) {
                 int type;
                if (c.getObjType() == HEART_COIN){
                 type = 0;
                g.drawImage(coinImgs[type][c.getAniIndex()],
                        (int) (c.getHitbox().x - c.getxDrawOffset() - xLvlOffset+260),
                        (int) (c.getHitbox().y - c.getyDrawOffset()+420),
                        COIN_WIDTH,
                        COIN_HEIGHT,
                        null);
                }
               else if (c.getObjType() == GOLD_COIN){
                    type = 1;
                g.drawImage(coinImgs[type][c.getAniIndex()],
                        (int) (c.getHitbox().x - c.getxDrawOffset() - xLvlOffset+960),
                        (int) (c.getHitbox().y - c.getyDrawOffset())+420,
                        COIN_WIDTH,
                        COIN_HEIGHT,
                        null);
               }
            }
        }
    }

   private void drawContainers(Graphics g, int xLvlOffset) {
       for (GameContainer gc : containers)
			if (gc.isActive()) {
				int type = 0;
				if (gc.getObjType() == BARREL)
					type = 1;
				g.drawImage(containerImgs[type][gc.getAniIndex()], (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset), (int) (gc.getHitbox().y - gc.getyDrawOffset()), CONTAINER_WIDTH,
						CONTAINER_HEIGHT, null);
			}
         /*else{
                     g.drawImage(containerImgs[0][gc.getAniIndex()], 
                            (int) (gc.getHitbox().x - gc.getxDrawOffset()-xLvlOffset),
                            (int) (gc.getHitbox().y - gc.getyDrawOffset()),
                           CONTAINER_WIDTH,
                           CONTAINER_HEIGHT,
                           null);
                }
                 g.drawImage(containerImgs[0][gc.getAniIndex()], 
                            (int) (gc.getHitbox().x - gc.getxDrawOffset()-xLvlOffset),
                            (int) (gc.getHitbox().y - gc.getyDrawOffset()),
                           CONTAINER_WIDTH,
                           CONTAINER_HEIGHT,
                           null);*/
  /*private void drawContainers(Graphics g, int xLvlOffset) {
        for (GameContainer gc : containers) {
            if (gc.isActive()) {
                int type;
                if (gc.getObjType() == BOX){
                 type = 0;
                g.drawImage(containerImgs[type][gc.getAniIndex()],
                        (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset+300),
                        (int) (gc.getHitbox().y - gc.getyDrawOffset()+430),
                        CONTAINER_WIDTH+20,
                        CONTAINER_HEIGHT+20,
                        null);
                }
               else if (gc.getObjType() == BARREL){
                    type = 1;
                g.drawImage(containerImgs[type][gc.getAniIndex()],
                        (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset+900),
                        (int) (gc.getHitbox().y - gc.getyDrawOffset())+400,
                        CONTAINER_WIDTH+20,
                        CONTAINER_HEIGHT+20,
                        null);
               }
            }
        }
    }
/*  public void removeCoin(Coin coin) {
        coins.remove(coin);
    }

    public ArrayList<Coin> getCoins() {
        return coins;
    }*/
	/*private void drawPortals(Graphics g, int xLvlOffset) {
        for (Portal p : portals) {
            if (p.isActive()) {
                int type;
                if (p.getObjType() == GREEN_PORTAL){
                 type = 0;
                g.drawImage(portalImgs[type][p.getAniIndex()],
                        (int) (p.getHitbox().x - p.getxDrawOffset() - xLvlOffset+80),
                        (int) (p.getHitbox().y - p.getyDrawOffset()+320),
                        PORTAL_WIDTH-30,
                        PORTAL_HEIGHT-30,
                        null);
                }
               else if (p.getObjType() == PURPLE_PORTAL){
                    type = 1;
                g.drawImage(portalImgs[type][p.getAniIndex()],
                        (int) (p.getHitbox().x - p.getxDrawOffset() - xLvlOffset+1040),
                        (int) (p.getHitbox().y - p.getyDrawOffset())+320,
                        PORTAL_WIDTH-30,
                        PORTAL_HEIGHT-30,
                        null);
               }
            }
        }
    }
            
    public void resetAllObjects(){
        for(Coin c: coins)
            c.reset();
        for(GameContainer gc: containers)
            gc.reset();
    }

}*/
