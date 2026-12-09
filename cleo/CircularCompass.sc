// by Meyvin Tweaks
// Circular Compass
// You need CLEO+: https://forum.mixmods.com.br/f141-gta3script-cleo/t5206-como-criar-scripts-com-cleo

// CONSTANTS
CONST_INT idCompass     10
CONST_INT idCompassBase 11

SCRIPT_START
{
WAIT 0
WAIT 0
WAIT 0
WAIT 0
WAIT 0
WAIT 0
LVAR_INT player_actor iTempVar
LVAR_INT is_in_interior is_hud_enabled is_opening_door hud_mode
LVAR_INT rwCompass
LVAR_INT i j     // mask texture pointers   
LVAR_FLOAT cam_x cam_y cam_z x y
LVAR_FLOAT at_x at_y at_z g
LVAR_FLOAT dx dy heading comp_rotation
LVAR_FLOAT px py sx sy                                          //neg_sx - not used

GOSUB loadCompTextures

GET_PLAYER_CHAR 0 player_actor
is_hud_enabled = TRUE

main_loop:
    IF IS_PLAYER_PLAYING player_actor
        CLEO_CALL get_screen_aspect_ratio 0 (iTempVar)      
        CLEO_CALL storeCurrentAspectRatio 0 (iTempVar)        

        GOSUB hudCheck
        GOSUB openDoorCheck
        GOSUB activeInteriorCheck       

        IF IS_ON_SCRIPTED_CUTSCENE  // checks if the "widescreen" mode is active
        OR IS_ON_CUTSCENE 
        //OR IS_HUD_VISIBLE 
        OR is_opening_door = TRUE
        OR is_hud_enabled = FALSE
        OR NOT is_in_interior = FALSE
            USE_TEXT_COMMANDS TRUE
        ELSE
            USE_TEXT_COMMANDS FALSE
            GOSUB drawCompass
        ENDIF

    ENDIF
    WAIT 0
GOTO main_loop

activeInteriorCheck:
    GET_AREA_VISIBLE (is_in_interior)
RETURN

hudCheck:
    READ_MEMORY 0xBA6769 4 FALSE (hud_mode)
    IF hud_mode = FALSE
        is_hud_enabled = FALSE
    ELSE
        is_hud_enabled = TRUE
    ENDIF
RETURN

openDoorCheck:
    READ_MEMORY 0x96A7CC 4 FALSE (iTempVar)
    IF iTempVar = 1
    OR iTempVar = 2
        is_opening_door = TRUE
    ELSE
        is_opening_door = FALSE
    ENDIF
RETURN

drawCompass:  
    CLEO_CALL getCurrentAspectRatio 0 (iTempVar)
    //PRINT_FORMATTED_NOW "~y~AspectRatio : ~w~%i" 1000 iTempVar   //DEBUG

    GET_ACTIVE_CAMERA_COORDINATES cam_x cam_y cam_z
    GET_ACTIVE_CAMERA_POINT_AT at_x at_y at_z
    dx = at_x - cam_x
    dy = at_y - cam_y

    GET_HEADING_FROM_VECTOR_2D dx dy heading
    comp_rotation = 360.0 + heading
    IF comp_rotation >= 360.0
        comp_rotation -= 360.0
    ENDIF

    comp_rotation /= 4.0    // Ring repeats NESW 4x
    SWITCH iTempVar // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5:4 |5: 32:15 (Widescreen Resolution)
        CASE 1  //16:9
            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 5.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 23.50  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 317.0  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 160.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 145.0  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 100.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 600.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 600.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 6.50 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 600.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 600.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 600.0  // y bottom middle half 2

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (58.25 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (58.25 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (68.0 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0
            BREAK
        CASE 2
            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 308.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 22.25  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 303.0  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 160.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 192.0  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 100.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 600.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 600.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 6.50 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 600.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 600.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 600.0  // y bottom middle half 2  

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (76.50 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (76.50 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (76.50 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0           
            BREAK 
        CASE 3
            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 38.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 22.25  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 311.50  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 160.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 108.0  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 300.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 170.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 300.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 30.0 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 430.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 120.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 500.0  // y bottom middle half 2

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (64.5 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (64.5 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (64.5 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0           
            BREAK         
        CASE 4
            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 40.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 22.25  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 300.50  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 170.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 141.0  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 300.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 170.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 300.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 28.0 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 430.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 180.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 500.0  // y bottom middle half 2

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (82.35 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (82.35 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (64.5 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0           
            BREAK          
        CASE 5
                                      //-+-----------------------WIP (not configured yet)

            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 40.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 3.25  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 300.50  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 147.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 87.10  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 300.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 170.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 300.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 2.0 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 430.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 180.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 500.0  // y bottom middle half 2

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (48.0 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (48.0 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (64.5 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0         

            BREAK                      
        DEFAULT
            GET_LABEL_POINTER BufferMask128 i
            WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
            WRITE_STRUCT_OFFSET i 4  4 238.0  // y top middle half 1
            WRITE_STRUCT_OFFSET i 8  4 22.25  // x top right corner 
            WRITE_STRUCT_OFFSET i 12 4 317.0  // y top middle half 2
            WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
            WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET i 24 4 160.25  // x bottom right corner 
            WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

            GET_LABEL_POINTER BufferMaskB128 j
            WRITE_STRUCT_OFFSET j 0  4 145.0  // x top left corner  
            WRITE_STRUCT_OFFSET j 4  4 100.0 // y top middle half 1
            WRITE_STRUCT_OFFSET j 8  4 600.0  // x top right corner 
            WRITE_STRUCT_OFFSET j 12 4 600.0  // y top middle half 2
            WRITE_STRUCT_OFFSET j 16 4 6.50 // x bottom left corner 
            WRITE_STRUCT_OFFSET j 20 4 600.0  // y bottom middle half 1
            WRITE_STRUCT_OFFSET j 24 4 600.0  // x bottom right corner 
            WRITE_STRUCT_OFFSET j 28 4 600.0  // y bottom middle half 2

            GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
            DRAW_SPRITE idCompassBase (58.25 380.5) (sx sy) 255 255 255 255        
            DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (58.25 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
            DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (68.0 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0
            BREAK
    ENDSWITCH
/*
    // DEBUG FOR MASKING POSITION
    GET_LABEL_POINTER BufferMask128 i
    WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
    WRITE_STRUCT_OFFSET i 4  4 5.0  // y top middle half 1
    WRITE_STRUCT_OFFSET i 8  4 23.50  // x top right corner 
    WRITE_STRUCT_OFFSET i 12 4 317.0  // y top middle half 2
    WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
    WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
    WRITE_STRUCT_OFFSET i 24 4 160.25  // x bottom right corner 
    WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

    GET_LABEL_POINTER BufferMaskB128 j
    WRITE_STRUCT_OFFSET j 0  4 145.0  // x top left corner  
    WRITE_STRUCT_OFFSET j 4  4 100.0 // y top middle half 1
    WRITE_STRUCT_OFFSET j 8  4 600.0  // x top right corner 
    WRITE_STRUCT_OFFSET j 12 4 600.0  // y top middle half 2
    WRITE_STRUCT_OFFSET j 16 4 6.50 // x bottom left corner 
    WRITE_STRUCT_OFFSET j 20 4 600.0  // y bottom middle half 1
    WRITE_STRUCT_OFFSET j 24 4 600.0  // x bottom right corner 
    WRITE_STRUCT_OFFSET j 28 4 600.0  // y bottom middle half 2

    x = 80.0
    y = 80.0
    WHILE TRUE
        WAIT 0
        IF IS_KEY_PRESSED 107
            g +=@ 5.0
        ENDIF
        IF IS_KEY_PRESSED 109
            g -=@ 5.0
        ENDIF
        
        IF IS_KEY_PRESSED VK_NUMPAD6
            x +=@ 5.0
        ENDIF
        IF IS_KEY_PRESSED VK_NUMPAD4
            x -=@ 5.0
        ENDIF
        IF IS_KEY_PRESSED VK_NUMPAD5
            y +=@ 5.0
        ENDIF
        IF IS_KEY_PRESSED VK_NUMPAD8
            y -=@ 5.0
        ENDIF

        GET_FIXED_XY_ASPECT_RATIO (140.0 140.0) (sx sy)
        USE_TEXT_COMMANDS FALSE

        DRAW_SPRITE idCompassBase (58.25 380.5) (sx sy) 255 255 255 255        
        DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (58.25 380.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
        DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (x y) (sx sy) 0.0 0.0 FALSE 4 i 255 255 255 255       

        PRINT_STRING_NOW "Drawning, (pos NUMPAD) (angle -+)" 10
    ENDWHILE
*/
RETURN

loadCompTextures:
    LOAD_TEXTURE_DICTIONARY circomp
    LOAD_SPRITE idCompass     "compass"
    LOAD_SPRITE idCompassBase "compass_base"
    GET_TEXTURE_FROM_SPRITE idCompass rwCompass
RETURN

}
SCRIPT_END

// CLEO_CALLS
{
//CLEO_CALL get_screen_aspect_ratio 0 var
get_screen_aspect_ratio:
    LVAR_FLOAT val[3] fResX fResY fAspectRatio
    LVAR_INT id
    CLEO_CALL getCurrentResolution 0 (fResX fResY)
    fAspectRatio = fResX
    fAspectRatio /= fResY
    val[0] = 16.0
    val[1] = 9.0
    val[2] = val[0]
    val[2] /= val[1]    //16:9
    IF fAspectRatio = val[2]    //16:9
        id = 1  // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5:4 |5: 32:15
        CLEO_RETURN 0 id
    ELSE
        val[0] = 4.0
        val[1] = 3.0
        val[2] = val[0]
        val[2] /= val[1]    //4:3
        IF fAspectRatio = val[2]    //4:3
            id = 2  // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5/4
            CLEO_RETURN 0 id
        ELSE
            val[0] = 16.0
            val[1] = 10.0
            val[2] = val[0]
            val[2] /= val[1]    //16:10
            IF fAspectRatio = val[2]    //16:10
                id = 3  // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5/4
                CLEO_RETURN 0 id
            ELSE
                val[0] = 5.0
                val[1] = 4.0
                val[2] = val[0]
                val[2] /= val[1]    //5:4
                IF fAspectRatio = val[2]    //5:4
                    id = 4  // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5:4
                    CLEO_RETURN 0 id

                ELSE
                    val[0] = 32.0
                    val[1] = 15.0
                    val[2] = val[0]
                    val[2] /= val[1]    //5:4
                    IF fAspectRatio = val[2]    //5:4
                        id = 5  // id:1 -16:9 | 2: -4:3 |3: - 16:10 |4: 5:4 |5: 32:15
                        CLEO_RETURN 0 id
                    ENDIF         
                ENDIF   
            ENDIF
        ENDIF
    ENDIF
CLEO_RETURN 0 0
}
{
//CLEO_CALL getCurrentResolution 0 (fX fY)
getCurrentResolution:
    LVAR_INT iresX iresY
    LVAR_FLOAT fresX fresY
    GET_CURRENT_RESOLUTION (iresX iresY)
    fresX =# iresX
    fresY =# iresY
CLEO_RETURN 0 (fresX fresY)
}
{
//CLEO_CALL storeCurrentAspectRatio 0 var
storeCurrentAspectRatio:
    LVAR_INT inVal
    LVAR_INT pActiveItem
    GET_LABEL_POINTER Screen_AspectRatio pActiveItem
    WRITE_MEMORY pActiveItem 4 inVal FALSE
CLEO_RETURN 0
}
{
//CLEO_CALL getCurrentAspectRatio 0 (var)
getCurrentAspectRatio:
    LVAR_INT pActiveItem
    GET_LABEL_POINTER Screen_AspectRatio (pActiveItem)
    READ_MEMORY (pActiveItem) 4 FALSE (pActiveItem)  
CLEO_RETURN 0 pActiveItem
}


// Memory Thread

Screen_AspectRatio:
DUMP
00000000    //id:1 - 16:9  | id:2 - 4:3
ENDDUMP


BufferMask128:
DUMP
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //32
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //64
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //96
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //128
ENDDUMP

BufferMaskB128:
DUMP
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //32
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //64
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //96
00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 //128
ENDDUMP




/*



                                    y top middle half 1    =    y top middle half 2
            x top left corner    __________________________||_________________________ x top right corner
                                 |                                                   |
                                 |                                                   |
                                 |                                                   |
                                 |                                                   |
                                 |                                                   |
         x bottom left corner    |_________________________||________________________| x bottom right corner

                                   y bottom middle half 1   =     y bottom middle half 2
  
                                                Increase Value = Move Up
                                                Decrease Value = Move Down



*/ 