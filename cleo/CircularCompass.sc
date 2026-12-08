// by Meyvin Tweaks
// Circular Compass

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
LVAR_INT player_actor rwCompass
LVAR_INT i j     // mask texture pointers   
LVAR_FLOAT cam_x cam_y cam_z x y
LVAR_FLOAT at_x at_y at_z g
LVAR_FLOAT dx dy heading comp_rotation
LVAR_FLOAT px py sx sy                                          //neg_sx - not used

GOSUB loadCompTextures

GET_PLAYER_CHAR 0 player_actor

main_loop:
    IF IS_PLAYER_PLAYING player_actor
        
        USE_TEXT_COMMANDS FALSE
        GOSUB drawCompass
        
    WAIT 0
    ENDIF
GOTO main_loop


drawCompass:
    GET_ACTIVE_CAMERA_COORDINATES cam_x cam_y cam_z
    GET_ACTIVE_CAMERA_POINT_AT at_x at_y at_z
    dx = at_x - cam_x
    dy = at_y - cam_y

    GET_HEADING_FROM_VECTOR_2D dx dy heading
    comp_rotation = 360.0 + heading
    IF comp_rotation >= 360.0
        comp_rotation -= 360.0
    ENDIF

    // Ring repeats NESW 4x
    comp_rotation /= 4.0

    // Mirroring the 'mirror'
    GET_FIXED_XY_ASPECT_RATIO (220.0 220.0) (sx sy)
    //DRAW_TEXTURE_PLUS rwCompassBase DRAW_EVENT_AFTER_DRAWING (58.0 421.5) (sx sy) 0.0 0.0 FALSE -1 -1 255 255 255 255
    DRAW_SPRITE idCompassBase (58.0 421.5) (sx sy) 255 255 255 255

    //neg_sx = 0.0 - sx //this variable is NOT used

    GET_LABEL_POINTER BufferMask128 i
    WRITE_STRUCT_OFFSET i 0  4 0.0  // x top left corner  
    WRITE_STRUCT_OFFSET i 4  4 238.0  // y top middle half 1
    WRITE_STRUCT_OFFSET i 8  4 22.25  // x top right corner 
    WRITE_STRUCT_OFFSET i 12 4 338.0  // y top middle half 2
    WRITE_STRUCT_OFFSET i 16 4 0.0  // x bottom left corner 
    WRITE_STRUCT_OFFSET i 20 4 465.0  // y bottom middle half 1
    WRITE_STRUCT_OFFSET i 24 4 60.25  // x bottom right corner 
    WRITE_STRUCT_OFFSET i 28 4 465.0  // y bottom middle half 2

    GET_LABEL_POINTER BufferMaskB128 j
    WRITE_STRUCT_OFFSET j 0  4 150.0  // x top left corner  
    WRITE_STRUCT_OFFSET j 4  4 100.0 // y top middle half 1
    WRITE_STRUCT_OFFSET j 8  4 600.0  // x top right corner 
    WRITE_STRUCT_OFFSET j 12 4 600.0  // y top middle half 2
    WRITE_STRUCT_OFFSET j 16 4 32.20 // x bottom left corner 
    WRITE_STRUCT_OFFSET j 20 4 600.0  // y bottom middle half 1
    WRITE_STRUCT_OFFSET j 24 4 600.0  // x bottom right corner 
    WRITE_STRUCT_OFFSET j 28 4 600.0  // y bottom middle half 2

    DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (58.0 421.65) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
    DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (68.0 421.5) (sx sy) 0.0 0.0 FALSE 4 j 255 255 255 0


/*  // DEBUG FOR MASKING POSITION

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

        DRAW_TEXTURE_PLUS 0 DRAW_EVENT_BEFORE_HUD (x y) (200.0 200.0) g 0.0 TRUE 4 j 255 255 255 180
        DRAW_TEXTURE_PLUS rwCompass DRAW_EVENT_AFTER_HUD (58.0 422.0) (sx sy) comp_rotation 0.0 FALSE 4 i 255 255 255 255
        //DRAW_TEXTURE_PLUS i DRAW_EVENT_BEFORE_HUD (300.0 300.0) (200.0 200.0) 0.0 0.0 TRUE 4 j 255 255 255 180
        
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
